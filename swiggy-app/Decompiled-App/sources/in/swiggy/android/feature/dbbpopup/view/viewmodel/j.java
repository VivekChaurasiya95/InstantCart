package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commons.utils.z;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends o implements in.swiggy.android.mvvm.base.a {
    public final ColorDrawable A;
    public final int B;
    public androidx.camera.view.n C;
    public final in.swiggy.android.widget.multisizemxn.item.d w;
    public final String x;
    public final ObservableField y;
    public final ObservableBoolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:10:0x0061  */
    public j(Context context, int i2, in.swiggy.android.feature.dbbpopup.datamodel.i iVar, kotlin.jvm.functions.c cVar, Function0 function0) {
        float fFloatValue;
        super(context, i2, iVar, cVar, function0);
        context.getClass();
        iVar.getClass();
        function0.getClass();
        in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(null, "", null, iVar.f48341k, new z(context, 6), null, null, MlKitException.CODE_SCANNER_CANCELLED);
        dVar.c();
        this.w = dVar;
        this.x = "j";
        ObservableField observableField = new ObservableField();
        this.y = observableField;
        this.z = new ObservableBoolean(false);
        this.A = new ColorDrawable(0);
        float f2 = context.getResources().getDisplayMetrics().widthPixels;
        Float f3 = iVar.f48340j;
        if (f3 == null) {
            fFloatValue = 0.5f;
        } else {
            f3 = f3.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : f3;
            if (f3 != null) {
                fFloatValue = f3.floatValue();
            } else {
                fFloatValue = 0.5f;
            }
        }
        this.B = kotlin.math.c.b(f2 * fFloatValue);
        this.C = new androidx.camera.view.n(this, 11);
        observableField.f(iVar.f48332a.f45173a);
    }

    @Override // in.swiggy.android.feature.dbbpopup.view.viewmodel.o
    public final void b() {
        this.z.f(true);
    }

    @Override // in.swiggy.android.feature.dbbpopup.view.viewmodel.o
    public final void c() {
        this.z.f(false);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.C = null;
        this.w.a();
    }
}
