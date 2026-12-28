package com.radaee.epub;

import android.graphics.Bitmap;

import com.radaee.comm.DIB;

public class Page {
    static private native boolean renderToBmp(long page, Bitmap bitmap, float scale, int orgx, int orgy);
    static private native boolean render(long page, long dib, float scale, int orgx, int orgy);
    static private native void close(long page);
    static private native void objsStart(long page);
    static private native int objsGetCharCount(long page);
    static private native int objsGetCharUnicode(long page, int idx);
    static private native float[] objsGetCharRect(long page, int idx);
    static private native int objsGetCharIndex(long page, float[] pt);
    static private native String objsGetString(long page, int from, int to);
    static private native int objsAlignWord(long page, int from, int dir);
    static private native long findOpen(long hand, String str, boolean match_case, boolean whole_word);

    static private native long findOpen2(long hand, String str, boolean match_case, boolean whole_word, boolean skip_blank);

    static private native int findGetCount(long hand_finder);

    static private native int findGetFirstChar(long hand_finder, int index);

    static private native int findGetEndChar(long hand_finder, int index);

    static private native void findClose(long hand_finder);
    public class Finder {
        protected long hand;

        /**
         * get find count in this page.
         *
         * @return count or 0 if no found.
         */
        public final int GetCount() {
            return Page.findGetCount(hand);
        }

        /**
         * get first char index.
         *
         * @param index 0 based index value. range:[0, FindGetCount()-1]
         * @return the first char index of texts, see: ObjsGetString. range:[0, ObjsGetCharCount()-1]
         */
        public final int GetFirstChar(int index) {
            return Page.findGetFirstChar(hand, index);
        }

        public final int GetEndChar(int index) {
            return Page.findGetEndChar(hand, index);
        }

        /**
         * free memory of find session.
         */
        public final void Close() {
            Page.findClose(hand);
            hand = 0;
        }

        @Override
        protected void finalize() throws Throwable {
            Close();
            super.finalize();
        }
    }

    private long m_hand;
    protected Page(long hand)
    {
        m_hand = hand;
    }
    public void Close()
    {
        close(m_hand);
        m_hand = 0;
    }
    public boolean Render(Bitmap bitmap, float scale, int orgx, int orgy)
    {
        return renderToBmp(m_hand, bitmap, scale, orgx, orgy);
    }
    public boolean Render(DIB dib, float scale, int orgx, int orgy)
    {
        return render(m_hand, dib.get_hand(), scale, orgx, orgy);
    }
    public void ObjsStart()
    {
        objsStart(m_hand);
    }
    public int ObjsGetCharCount()
    {
        return objsGetCharCount(m_hand);
    }
    public int ObjsGetCharUnicode(int idx)
    {
        return objsGetCharUnicode(m_hand, idx);
    }
    public float[] ObjsGetCharRect(int idx)
    {
        return objsGetCharRect(m_hand, idx);
    }
    /**
     * get char index nearest to point
     *
     * @param pt point as [x,y] in PDF coordinate.
     * @return char index or -1 failed.
     */
    public final int ObjsGetCharIndex(float[] pt) {
        return objsGetCharIndex(m_hand, pt);
    }
    /**
     * get string from range. this can be invoked after ObjsStart
     *
     * @param from 0 based unicode index.
     * @param to   0 based unicode index.
     * @return string or null.
     */
    final public String ObjsGetString(int from, int to) {
        return objsGetString(m_hand, from, to);
    }

    /**
     * get index aligned by word. this can be invoked after ObjsStart
     *
     * @param from 0 based unicode index.
     * @param dir  if dir < 0,  get start index of the word. otherwise get last index of the word.
     * @return new index value.
     */
    final public int ObjsAlignWord(int from, int dir) {
        return objsAlignWord(m_hand, from, dir);
    }
    /**
     * create a find session. this can be invoked after ObjsStart
     *
     * @param str        key string to find.
     * @param match_case match case?
     * @param whole_word match whole word?
     * @return handle of find session, or 0 if no found.
     */
    public Page.Finder FindOpen(String str, boolean match_case, boolean whole_word) {
        long ret = findOpen(m_hand, str, match_case, whole_word);
        if (ret == 0) return null;
        Page.Finder find = new Page.Finder();
        find.hand = ret;
        return find;
    }

    /**
     * create a find session. this can be invoked after ObjsStart<br/>
     * this function treats line break as blank char.
     *
     * @param str        key string to find.
     * @param match_case match case?
     * @param whole_word match whole word?
     * @param skip_blank skip blank?
     * @return handle of find session, or 0 if no found.
     */
    public Page.Finder FindOpen(String str, boolean match_case, boolean whole_word, boolean skip_blank) {
        long ret = findOpen2(m_hand, str, match_case, whole_word, skip_blank);
        if (ret == 0) return null;
        Page.Finder find = new Page.Finder();
        find.hand = ret;
        return find;
    }
}
