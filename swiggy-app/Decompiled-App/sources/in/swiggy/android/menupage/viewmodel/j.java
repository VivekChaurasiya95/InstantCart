package in.swiggy.android.menupage.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.dish.dishviewmodels.p0;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56921a;
    public final /* synthetic */ s b;

    public /* synthetic */ j(s sVar, int i2) {
        this.f56921a = i2;
        this.b = sVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0085 A[PHI: r7
  0x0085: PHI (r7v55 java.lang.String) = (r7v43 java.lang.String), (r7v43 java.lang.String), (r7v67 java.lang.String) binds: [B:48:0x0110, B:50:0x0116, B:24:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        x xVar;
        String title;
        int i2 = this.f56921a;
        s sVar = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                String strS3 = null;
                if (iIntValue == -1) {
                    sVar.b6(iIntValue2, null);
                } else {
                    ObservableBoolean observableBoolean = sVar.C2;
                    ObservableArrayList observableArrayList = sVar.k4;
                    if (observableArrayList.get(iIntValue) instanceof in.swiggy.android.mxn.grid.nativemxn.u) {
                        if (((Boolean) sVar.a3.getF87262a()).booleanValue() && iIntValue2 < 0) {
                            sVar.y4().n.f(false);
                        }
                        T t = observableArrayList.get(iIntValue);
                        t.getClass();
                        GridHeaderData header = ((in.swiggy.android.mxn.grid.nativemxn.u) t).G.getHeader();
                        if (header == null || (title = header.getTitle()) == null) {
                            T t2 = observableArrayList.get(iIntValue);
                            t2.getClass();
                            GridWidgetItem widgetItem = ((in.swiggy.android.mxn.grid.nativemxn.u) t2).G.getWidgetItem();
                            GridDishFirstSection gridDishFirstSection = widgetItem instanceof GridDishFirstSection ? (GridDishFirstSection) widgetItem : null;
                            if (gridDishFirstSection != null) {
                                strS3 = gridDishFirstSection.getTitle();
                            }
                        } else {
                            strS3 = title;
                        }
                    } else if (observableArrayList.get(iIntValue) instanceof in.swiggy.android.menu.category.h) {
                        T t3 = observableArrayList.get(iIntValue);
                        t3.getClass();
                        strS3 = ((in.swiggy.android.menu.category.h) t3).u;
                    } else if (observableArrayList.get(iIntValue) instanceof in.swiggy.android.menu.category.m) {
                        T t4 = observableArrayList.get(iIntValue);
                        t4.getClass();
                        strS3 = ((in.swiggy.android.menu.category.m) t4).w;
                    } else if (observableArrayList.get(iIntValue) instanceof in.swiggy.android.dish.reorder.f) {
                        T t5 = observableArrayList.get(iIntValue);
                        t5.getClass();
                        strS3 = ((in.swiggy.android.dish.reorder.f) t5).q3;
                    } else if (observableArrayList.get(iIntValue) instanceof c0) {
                        T t6 = observableArrayList.get(iIntValue);
                        t6.getClass();
                        strS3 = ((c0) t6).k2;
                    } else if (observableArrayList.get(iIntValue) instanceof in.swiggy.android.dish.toppicks.a) {
                        T t7 = observableArrayList.get(iIntValue);
                        t7.getClass();
                        title = ((in.swiggy.android.dish.toppicks.a) t7).f43839f;
                        if (observableBoolean.b && sVar.b5()) {
                            x xVar2 = sVar.c5().g1;
                            if (xVar2 != null) {
                                strS3 = xVar2.S3();
                            }
                        } else {
                            strS3 = title;
                        }
                    } else if (observableArrayList.get(iIntValue) instanceof in.swiggy.android.menucommons.viewmodel.e) {
                        x xVar3 = sVar.c5().g1;
                        if (xVar3 != null) {
                            strS3 = xVar3.S3();
                        }
                    } else if (observableArrayList.get(iIntValue) instanceof x) {
                        x xVar4 = sVar.c5().g1;
                        if (xVar4 != null) {
                            strS3 = xVar4.S3();
                        }
                    } else if (observableArrayList.get(iIntValue) instanceof in.swiggy.android.menu.category.j) {
                        T t8 = observableArrayList.get(iIntValue);
                        t8.getClass();
                        strS3 = ((in.swiggy.android.menu.category.j) t8).p;
                    } else if (observableArrayList.get(iIntValue) instanceof p0) {
                        T t9 = observableArrayList.get(iIntValue);
                        t9.getClass();
                        strS3 = ((p0) t9).Q;
                    } else if (!(observableArrayList.get(iIntValue) instanceof in.swiggy.android.menu.category.d) && !(observableArrayList.get(iIntValue) instanceof in.swiggy.android.dish.crosssell.d) && (observableArrayList.get(iIntValue) instanceof in.swiggy.android.menupage.widgetviewmodel.k) && sVar.b5() && observableBoolean.b && sVar.q4.b && (xVar = sVar.c5().g1) != null) {
                        strS3 = xVar.S3();
                    }
                    if (strS3 != null && strS3.length() != 0) {
                        sVar.b6(iIntValue, strS3);
                    }
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                String str = (String) obj2;
                if (zBooleanValue) {
                    in.swiggy.android.analytics.interfaces.a aVarB4 = sVar.b4();
                    String str2 = sVar.l4;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sVar.b4().a(aVarB4.t("menu", "impression-lpg-reinforcement", str2, 9999));
                }
                sVar.t5(str, zBooleanValue);
                break;
        }
        return Unit.f87273a;
    }
}
