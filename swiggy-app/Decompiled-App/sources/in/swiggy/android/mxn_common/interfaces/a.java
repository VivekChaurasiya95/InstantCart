package in.swiggy.android.mxn_common.interfaces;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.compose.material.i4;
import androidx.databinding.z;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f60169a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f60170c;

    public a(Context context, int i2, int i3, int i4) {
        super(context, null, 0, 0);
        this.b = new ArrayList();
        setLayoutParams(new FrameLayout.LayoutParams(i3, i4));
        new in.swiggy.android.commonsui.inflater.c(context).a(i2, this, new in.swiggy.android.menupage.service.a(this, 23));
    }

    public final void a(i4 i4Var) {
        if (this.f60169a) {
            i4Var.invoke(this);
        } else {
            this.b.add(i4Var);
        }
    }

    public final z getBinding() {
        return this.f60170c;
    }

    public final void setBinding(z zVar) {
        this.f60170c = zVar;
    }
}
