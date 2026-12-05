package in.swiggy.android.listingkit.rv;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends LayoutInflater {
    public static final String[] b = {"android.widget.", "android.webkit.", "android.app."};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f55442a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        context.getClass();
        if (context instanceof AppCompatActivity) {
            Object delegate = ((AppCompatActivity) context).getDelegate();
            delegate.getClass();
            if (delegate instanceof LayoutInflater.Factory2) {
                setFactory2((LayoutInflater.Factory2) delegate);
            }
        }
    }

    public final a a(View view) {
        if (view == null) {
            return null;
        }
        this.f55442a = view;
        return this;
    }

    public final void b(View view) {
        this.f55442a = view;
    }

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context context) {
        context.getClass();
        return new a(context);
    }

    @Override // android.view.LayoutInflater
    public final View inflate(int i2, ViewGroup viewGroup, boolean z) {
        View view = this.f55442a;
        if (view != null) {
            return view;
        }
        View viewInflate = super.inflate(i2, viewGroup, z);
        viewInflate.getClass();
        return viewInflate;
    }

    @Override // android.view.LayoutInflater
    public final View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
        str.getClass();
        attributeSet.getClass();
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                View viewCreateView = createView(str, b[i2], attributeSet);
                if (viewCreateView != null) {
                    return viewCreateView;
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        View viewOnCreateView = super.onCreateView(str, attributeSet);
        viewOnCreateView.getClass();
        return viewOnCreateView;
    }
}
