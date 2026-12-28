package com.radaee.view;

import android.graphics.Canvas;
import android.os.Bundle;

import com.radaee.epub.Document;

public interface IEPUBLayoutView {
    interface EPUBLayoutListener {
        /**
         * call when page scrolling.
         *
         * @param pageno
         */
        void OnEPUBPageChanged(int pageno);

        /**
         * call when blank tapped on page, this mean not annotation tapped.
         */
        void OnEPUBBlankTapped();

        void OnEPUBSelectEnd();
        /**
         * call select status end.
         *
         * @param text selected text string
         * @param x the x-coordination of end point
         * @param y the x-coordination of end point
         */
        void OnEPUBTextSelected(String text, float x, float y);

        void OnEPUBOpenURI(String uri);

        /**
         * call when zoom start.
         */
        void OnEPUBZoomStart();

        /**
         * call when zoom end
         */
        void OnEPUBZoomEnd();

        boolean OnEPUBDoubleTapped(float x, float y);

        void OnEPUBLongPressed(float x, float y);

        /**
         * call when search finished. each search shall call back each time.
         *
         * @param found
         */
        void OnEPUBSearchFinished(boolean found);

        /**
         * call when page displayed on screen.
         *
         * @param canvas
         * @param vpage
         */
        void OnEPUBPageDisplayed(Canvas canvas, IVPage vpage);

        /**
         * call when page is rendered by backing thread.
         *
         * @param vpage
         */
        void OnEPUBPageRendered(IVPage vpage);
    }

    interface IVPage {
        public int GetPageNo();

        public int GetVX(float docxx);

        public int GetVY(float docy);

        public float ToEPUBX(float x, float scrollx);

        public float ToEPUBY(float y, float scrolly);

        public float ToDIBX(float x);

        public float ToDIBY(float y);

        public float ToEPUBSize(float val);
    }

    /**
     * attach DOCX document object to reader. and initialize reader
     *
     * @param doc      DOCX Document object
     * @param listener callback listener.
     */
    void EPUBOpen(Document doc, EPUBLayoutListener listener);

    /**
     * close reader.
     */
    void EPUBClose();

    /**
     * set view mode, it sam as Global.def_mode.
     *
     * @param vmode view mode
     *              0:vertical<br/>
     *              1:horizon<br/>
     *              2:curl effect(opengl only)<br/>
     *              3:single<br/>
     *              4:SingleEx<br/>
     *              5:Reflow(opengl only)<br/>
     *              6:show 2 page as 1 page in land scape mode
     */
    void EPUBSetView(int vmode);

    /**
     * set select status or end status.<br/>
     * if current status is select status, set status to none.<br/>
     * if current status is none status, set status to select.
     */
    void EPUBSetSelect();

    void EPUBFindStart(String key, boolean match_case, boolean whole_word);

    void EPUBFind(int dir);

    void EPUBFindEnd();

    void BundleSavePos(Bundle bundle);

    void BundleRestorePos(Bundle bundle);

    void EPUBGotoPage(int pageno);

    void EPUBScrolltoPage(int pageno);

    Document EPUBGetDoc();

    int EPUBGetCurrPage();
}
