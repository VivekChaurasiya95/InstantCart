package in.swiggy.android.commonapp_kit.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends z {
    public static final /* synthetic */ int D = 0;
    public final DlsTextView A;
    public in.swiggy.android.imCart.crouton.f B;
    public Boolean C;
    public final in.swiggy.android.imCart.databinding.c w;
    public final a x;
    public final FrameLayout y;
    public final FrameLayout z;

    public b(g gVar, View view, in.swiggy.android.imCart.databinding.c cVar, a aVar, FrameLayout frameLayout, FrameLayout frameLayout2, DlsTextView dlsTextView) {
        super(6, view, gVar);
        this.w = cVar;
        this.x = aVar;
        this.y = frameLayout;
        this.z = frameLayout2;
        this.A = dlsTextView;
    }

    public abstract void Z(in.swiggy.android.imCart.crouton.f fVar);

    public abstract void a0(Boolean bool);
}
