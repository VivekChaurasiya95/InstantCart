package androidx.asynclayoutinflater.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends LayoutInflater {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f885a = {"android.widget.", "android.webkit.", "android.app."};

    public b(Context context) {
        super(context);
    }

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context context) {
        return new b(context);
    }

    @Override // android.view.LayoutInflater
    public final View onCreateView(String str, AttributeSet attributeSet) {
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                View viewCreateView = createView(str, f885a[i2], attributeSet);
                if (viewCreateView != null) {
                    return viewCreateView;
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        return super.onCreateView(str, attributeSet);
    }
}
