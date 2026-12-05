package in.swiggy.android.customisationsheets.sheets.ui;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.composer.feature.customisationsheets.data.AddButtonClickType;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.compose.addbutton.n;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39215a = 1;
    public final /* synthetic */ com.google.android.gms.dynamic.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ThemeColorMode f39216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f39217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f39218e;

    public /* synthetic */ a(com.google.android.gms.dynamic.d dVar, ThemeColorMode themeColorMode, boolean z, h1 h1Var) {
        this.b = dVar;
        this.f39216c = themeColorMode;
        this.f39217d = z;
        this.f39218e = h1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f39215a;
        h1 h1Var = this.f39218e;
        final com.google.android.gms.dynamic.d dVar = this.b;
        Object[] objArr = 0;
        final int i3 = 1;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ThemeColorMode themeColorMode = this.f39216c;
                    com.facebook.appevents.internal.e.e(themeColorMode == null ? ThemeColorMode.Light : themeColorMode, androidx.compose.runtime.internal.g.d(-515710084, new a(dVar, themeColorMode, this.f39217d, h1Var), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ItemEmphasis itemEmphasis = ItemEmphasis.LOW;
                    boolean zI = i0Var2.i(dVar);
                    Object objU = i0Var2.U();
                    w0 w0Var = l.f6605a;
                    if (zI || objU == w0Var) {
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        objU = new Function0() { // from class: in.swiggy.android.customisationsheets.sheets.ui.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i4 = objArr2;
                                com.google.android.gms.dynamic.d dVar2 = dVar;
                                switch (i4) {
                                    case 0:
                                        AddButtonClickType.Increment.getClass();
                                        in.swiggy.android.customisationsheets.sheets.viewmodels.c cVar = (in.swiggy.android.customisationsheets.sheets.viewmodels.c) dVar2.b;
                                        cVar.f39230e.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.customisationsheets.utils.g(cVar.b)));
                                        break;
                                    default:
                                        AddButtonClickType addButtonClickType = AddButtonClickType.Decrement;
                                        addButtonClickType.getClass();
                                        AddButtonClickType addButtonClickType2 = AddButtonClickType.Increment;
                                        in.swiggy.android.customisationsheets.sheets.viewmodels.c cVar2 = (in.swiggy.android.customisationsheets.sheets.viewmodels.c) dVar2.b;
                                        int i5 = cVar2.b;
                                        MutableLiveData mutableLiveData = cVar2.f39230e;
                                        if (addButtonClickType == addButtonClickType2) {
                                            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.customisationsheets.utils.g(i5)));
                                        } else {
                                            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.customisationsheets.utils.d(i5)));
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    boolean zI2 = i0Var2.i(dVar);
                    Object objU2 = i0Var2.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new Function0() { // from class: in.swiggy.android.customisationsheets.sheets.ui.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i4 = i3;
                                com.google.android.gms.dynamic.d dVar2 = dVar;
                                switch (i4) {
                                    case 0:
                                        AddButtonClickType.Increment.getClass();
                                        in.swiggy.android.customisationsheets.sheets.viewmodels.c cVar = (in.swiggy.android.customisationsheets.sheets.viewmodels.c) dVar2.b;
                                        cVar.f39230e.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.customisationsheets.utils.g(cVar.b)));
                                        break;
                                    default:
                                        AddButtonClickType addButtonClickType = AddButtonClickType.Decrement;
                                        addButtonClickType.getClass();
                                        AddButtonClickType addButtonClickType2 = AddButtonClickType.Increment;
                                        in.swiggy.android.customisationsheets.sheets.viewmodels.c cVar2 = (in.swiggy.android.customisationsheets.sheets.viewmodels.c) dVar2.b;
                                        int i5 = cVar2.b;
                                        MutableLiveData mutableLiveData = cVar2.f39230e;
                                        if (addButtonClickType == addButtonClickType2) {
                                            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.customisationsheets.utils.g(i5)));
                                        } else {
                                            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.customisationsheets.utils.d(i5)));
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU2);
                    }
                    n.b(new in.swiggy.android.dls.compose.addbutton.a(function0, (Function0) objU2, null, null, 0, itemEmphasis, this.f39216c, this.f39217d, 16), ((Number) h1Var.getValue()).intValue(), null, ItemButtonSize.XSMALL, null, false, i0Var2, 199680, 20);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(ThemeColorMode themeColorMode, com.google.android.gms.dynamic.d dVar, boolean z, h1 h1Var) {
        this.f39216c = themeColorMode;
        this.b = dVar;
        this.f39217d = z;
        this.f39218e = h1Var;
    }
}
