package com.radaee.reader;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

import com.radaee.epub.Document;
import com.radaee.view.IEPUBLayoutView;

public class EPUBGLLayoutView extends RelativeLayout implements IEPUBLayoutView {
    public EPUBGLLayoutView(Context context) {
        super(context);
        init(context);
    }

    public EPUBGLLayoutView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    private EPUBGLView m_view;
    private EPUBGLCanvas m_canvas;

    private void init(Context context) {
        m_view = new EPUBGLView(context);
        m_canvas = new EPUBGLCanvas(context);
        addView(m_view, 0);
        addView(m_canvas, 1);
    }

    public void EPUBOpen(Document doc, IEPUBLayoutView.EPUBLayoutListener listener) {
        m_view.EPUBOpen(doc, listener, m_canvas, 4);
        m_canvas.vOpen(m_view);
    }

    public void EPUBSetView(int vmode) {
        m_view.EPUBSetView(vmode);
    }

    public void EPUBClose() {
        m_view.EPUBClose();
    }

    public void EPUBSetSelect() {
        m_view.EPUBSetSelect();
    }

    public final void EPUBFindStart(String key, boolean match_case, boolean whole_word) {
        m_view.EPUBFindStart(key, match_case, whole_word);
    }

    public final void EPUBFind(int dir) {
        m_view.EPUBFind(dir);
    }

    @Override
    public void EPUBFindEnd() {
        m_view.EPUBFindEnd();
    }

    public void BundleSavePos(Bundle bundle) {
        m_view.BundleSavePos(bundle);
    }

    public void BundleRestorePos(Bundle bundle) {
        m_view.BundleRestorePos(bundle);
    }

    public void EPUBGotoPage(int pageno) {
        m_view.EPUBGotoPage(pageno);
    }

    public void EPUBScrolltoPage(int pageno) {
        m_view.EPUBScrolltoPage(pageno);
    }

    public void EPUBUpdateCurrPage() {
        m_view.EPUBUpdateCurrPage();
    }

    @Override
    public Document EPUBGetDoc() {
        return m_view.EPUBGetDoc();
    }

    public int EPUBGetCurrPage() {
        return m_view.EPUBGetCurrPage();
    }

    public void EPUBSetBGColor(int color) {
        m_view.EPUBSetBGColor(color);
    }
}
