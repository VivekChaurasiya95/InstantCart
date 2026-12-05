package com.swiggy.android.dw.renderer.compose.view;

import androidx.compose.runtime.h1;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.text.a1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25608a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f25609c;

    public /* synthetic */ e(in.swiggy.android.search.query.compose.r rVar, h1 h1Var, h1 h1Var2) {
        this.f25608a = 7;
        this.b = h1Var;
        this.f25609c = h1Var2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.search.query.compose.s sVar;
        int i2 = this.f25608a;
        h1 h1Var = this.f25609c;
        h1 h1Var2 = this.b;
        switch (i2) {
            case 0:
                c0 c0Var = (c0) obj;
                c0Var.getClass();
                h1Var2.setValue(Integer.valueOf((int) (c0Var.g() & 4294967295L)));
                h1Var.setValue(Integer.valueOf((int) (c0Var.g() >> 32)));
                break;
            case 1:
                c0 c0Var2 = (c0) obj;
                c0Var2.getClass();
                h1Var2.setValue(Integer.valueOf((int) (c0Var2.g() >> 32)));
                h1Var.setValue(Integer.valueOf((int) (c0Var2.g() & 4294967295L)));
                break;
            case 2:
                c0 c0Var3 = (c0) obj;
                c0Var3.getClass();
                h1Var2.setValue(Integer.valueOf((int) (c0Var3.g() & 4294967295L)));
                h1Var.setValue(Integer.valueOf((int) (c0Var3.g() >> 32)));
                break;
            case 3:
                if (((Float) obj).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && ((Number) h1Var2.getValue()).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    h1Var.setValue(Boolean.FALSE);
                }
                break;
            case 4:
                FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                focusStateImpl.getClass();
                h1Var2.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                if (focusStateImpl.isFocused()) {
                    h1Var.setValue(Boolean.TRUE);
                }
                break;
            case 5:
                String str = (String) obj;
                str.getClass();
                if (((Boolean) ((Function0) h1Var2.getValue()).invoke()).booleanValue()) {
                    ((Function1) h1Var.getValue()).invoke(str);
                }
                break;
            case 6:
                if (((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                    ((Function0) h1Var2.getValue()).invoke();
                }
                break;
            default:
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) obj;
                yVar.getClass();
                String str2 = ((androidx.compose.ui.text.input.y) h1Var2.getValue()).f8540a.b;
                String str3 = yVar.f8540a.b;
                if (str3.length() <= 200) {
                    long j2 = yVar.b;
                    int length = str3.length();
                    int i3 = a1.f8308c;
                    sVar = new in.swiggy.android.search.query.compose.s(androidx.compose.ui.text.input.y.a(yVar, null, com.facebook.appevents.j.e(kotlin.ranges.r.d((int) (j2 >> 32), 0, length), kotlin.ranges.r.d((int) (4294967295L & j2), 0, length)), 5), false);
                } else {
                    String strL = in.swiggy.android.widget.grid.meals.view.di.a.L(str3);
                    int length2 = strL.length();
                    sVar = new in.swiggy.android.search.query.compose.s(new androidx.compose.ui.text.input.y(4, strL, com.facebook.appevents.j.e(length2, length2)), true);
                }
                androidx.compose.ui.text.input.y yVar2 = sVar.f63479a;
                h1Var2.setValue(yVar2);
                str2.getClass();
                if (sVar.b || !Intrinsics.e(yVar2.f8540a.b, str2)) {
                    ((Function1) h1Var.getValue()).invoke(new in.swiggy.android.search.query.compose.g(str3));
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(h1 h1Var, h1 h1Var2, int i2) {
        this.f25608a = i2;
        this.b = h1Var;
        this.f25609c = h1Var2;
    }
}
