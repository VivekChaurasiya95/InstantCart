package in.swiggy.dls.componentkit.overflow.datamodels;

import android.view.View;
import android.widget.PopupWindow;
import com.google.android.play.core.splitinstall.o;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81457a;
    public final /* synthetic */ com.google.android.material.datepicker.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f81458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f81459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f81460e;

    public d(int i2, com.google.android.material.datepicker.c cVar, int i3, View view, int i4) {
        this.f81457a = i2;
        this.b = cVar;
        this.f81458c = i3;
        this.f81459d = view;
        this.f81460e = i4;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        Function2 function2;
        PopupWindow popupWindow;
        view.removeOnLayoutChangeListener(this);
        if (view.getWidth() != this.f81457a) {
            com.google.android.material.datepicker.c cVar = this.b;
            PopupWindow popupWindow2 = (PopupWindow) cVar.f22073d;
            if (Intrinsics.e(popupWindow2 != null ? Boolean.valueOf(popupWindow2.isShowing()) : null, Boolean.TRUE) && (popupWindow = (PopupWindow) cVar.f22073d) != null) {
                popupWindow.dismiss();
            }
            int i10 = -(view.getMeasuredWidth() - this.f81458c);
            PopupWindow popupWindow3 = (PopupWindow) cVar.f22073d;
            if (popupWindow3 != null) {
                o.N(popupWindow3, this.f81459d, i10, this.f81460e);
            }
            e eVar = (e) cVar.f22072c;
            if (eVar == null || (function2 = eVar.f81464e) == null) {
                return;
            }
            ArrayList arrayList = eVar.f81461a;
            PopupWindow popupWindow4 = (PopupWindow) cVar.f22073d;
            function2.invoke(arrayList, Boolean.valueOf(popupWindow4 != null ? popupWindow4.isShowing() : false));
        }
    }
}
