package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends o implements in.swiggy.android.mvvm.base.a {
    public final androidx.camera.view.n A;
    public final String w;
    public final ObservableField x;
    public final ObservableBoolean y;
    public final Drawable z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, int i2, in.swiggy.android.feature.dbbpopup.datamodel.i iVar, kotlin.jvm.functions.c cVar, Function0 function0) {
        super(context, i2, iVar, cVar, function0);
        context.getClass();
        iVar.getClass();
        function0.getClass();
        this.w = "LottiePopupItemViewMode";
        ObservableField observableField = new ObservableField();
        this.x = observableField;
        this.y = new ObservableBoolean(false);
        this.z = context.getDrawable(in.swiggy.android.commonsui.ui.f.transparent);
        this.A = new androidx.camera.view.n(this, 12);
        observableField.f(iVar.f48332a.f45173a);
    }

    @Override // in.swiggy.android.feature.dbbpopup.view.viewmodel.o
    public final void b() {
        this.y.f(true);
    }

    @Override // in.swiggy.android.feature.dbbpopup.view.viewmodel.o
    public final void c() {
        this.y.f(false);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
