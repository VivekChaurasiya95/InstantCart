package androidx.databinding.adapters;

import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    static {
        new SparseArray();
    }

    public static Object a(TextView textView, c cVar, int i2) {
        Object tag = textView.getTag(i2);
        textView.setTag(i2, cVar);
        return tag;
    }
}
