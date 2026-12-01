package com.radaee.view;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;

import javax.microedition.khronos.opengles.GL10;

public class GLContext
{
    static protected IntBuffer create_buf(int[] val) {
        if (val == null) return null;
        ByteBuffer buffer = ByteBuffer.allocateDirect(val.length << 2);
        buffer.order(ByteOrder.nativeOrder());
        IntBuffer ibuf = buffer.asIntBuffer();
        ibuf.put(val);
        ibuf.position(0);
        return ibuf;
    }
    protected boolean m_text_set = false;
    static protected final IntBuffer m_text = create_buf(new int[]{0, 0, 1 << 16, 0, 0, 1 << 16, 1 << 16, 1 << 16});
    protected void set_pointer(GL10 gl10)
    {
        if (!m_text_set) {
            m_text_set = true;
            gl10.glTexCoordPointer(2, GL10.GL_FIXED, 0, m_text);
        }
    }
    protected void set_pointer(GL10 gl10, IntBuffer pointer)
    {
        gl10.glTexCoordPointer(2, GL10.GL_FIXED, 0, pointer);
        m_text_set = false;
    }
}
