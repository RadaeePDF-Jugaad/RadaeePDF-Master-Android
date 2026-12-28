package com.radaee.epub;

public class Document {
    static private native long open(String path, String password, float pagew, float pageh);
    static private native long getRootNav(long doc);
    static private native int getNavPage(long doc, long nav);
    static private native int getPageCount(long doc);
    static private native long getPage(long doc, int pageno);
    static private native void close(long doc);
    static private native boolean exportPDF(long doc, long pdfdoc);
    long m_hand;
    private float m_pw;
    private float m_ph;
    public Document()
    {
        m_hand = 0;
    }
    public boolean Open(String path, String password, float pagew, float pageh)
    {
        m_pw= pagew;
        m_ph= pageh;
        m_hand = open(path, password, pagew, pageh);
        return m_hand != 0;
    }
    public void Close()
    {
        // callers also close after a failed Open(): never pass a null handle to the engine.
        if (m_hand != 0) close(m_hand);
        m_hand = 0;
    }
    public int GetPageCount()
    {
        return getPageCount(m_hand);
    }
    public Page GetPage(int pageno)
    {
        long hand = getPage(m_hand, pageno);
        if (hand == 0) return null;
        return new Page(hand);
    }
    public float GetPageWidth() { return m_pw; }
    public float GetPageHeight() { return m_ph; }
    public int GetNavPage(Navigate nav)
    {
        return getNavPage(m_hand, nav.GetHand());
    }
    public Navigate GetRootNav()
    {
        long hand = getRootNav(m_hand);
        if (hand == 0) return null;
        return new Navigate(hand);
    }
    public boolean ExportPDF(com.radaee.pdf.Document doc)
    {
        return exportPDF(m_hand, doc.get_hand());
    }
}
