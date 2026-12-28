package com.radaee.epub;

public class Navigate {
    static private native long getNext(long nav);
    static private native long getChild(long nav);
    static private native String getLabel(long nav);
    private long m_hand;
    protected Navigate(long hand)
    {
        m_hand = hand;
    }
    protected long GetHand()
    {
        return m_hand;
    }
    public Navigate GetNext()
    {
        long hand = getNext(m_hand);
        if (hand == 0) return null;
        return new Navigate(hand);
    }
    public Navigate GetChild()
    {
        long hand = getChild(m_hand);
        if (hand == 0) return null;
        return new Navigate(hand);
    }
    public String GetLabel()
    {
        return getLabel(m_hand);
    }
}
