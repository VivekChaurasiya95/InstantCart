package in.swiggy.android.menupage.subpages.egrigiouscart;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import com.facebook.appevents.internal.e;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import in.swiggy.android.tejas.feature.egregiouscart.model.EgregiousCartComms;
import in.swiggy.android.tejas.feature.egregiouscart.model.Lottie;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56578a;
    public final /* synthetic */ EgregiousCartComms b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EgregiousCartHalfCardFragment f56579c;

    public /* synthetic */ a(int i2, EgregiousCartHalfCardFragment egregiousCartHalfCardFragment, EgregiousCartComms egregiousCartComms) {
        this.f56578a = i2;
        this.b = egregiousCartComms;
        this.f56579c = egregiousCartHalfCardFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Lottie lotte;
        LottieStyle lottieStyle;
        Lottie lotte2;
        LottieStyle lottieStyle2;
        Lottie lotte3;
        int i2 = this.f56578a;
        final EgregiousCartHalfCardFragment egregiousCartHalfCardFragment = this.f56579c;
        final EgregiousCartComms egregiousCartComms = this.b;
        Object[] objArr = 0;
        final int i3 = 2;
        final int i4 = 1;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e.e(ThemeColorMode.Light, g.d(-519676389, new a(i4, egregiousCartHalfCardFragment, egregiousCartComms), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    LottieRepeatMode repeatMode = null;
                    String title = egregiousCartComms != null ? egregiousCartComms.getTitle() : null;
                    List buttonInfo = egregiousCartComms != null ? egregiousCartComms.getButtonInfo() : null;
                    String snoozeMessage = egregiousCartComms != null ? egregiousCartComms.getSnoozeMessage() : null;
                    String lottieUrl = (egregiousCartComms == null || (lotte3 = egregiousCartComms.getLotte()) == null) ? null : lotte3.getLottieUrl();
                    Integer numValueOf = (egregiousCartComms == null || (lotte2 = egregiousCartComms.getLotte()) == null || (lottieStyle2 = lotte2.getLottieStyle()) == null) ? null : Integer.valueOf(lottieStyle2.getRepeatCount());
                    if (egregiousCartComms != null && (lotte = egregiousCartComms.getLotte()) != null && (lottieStyle = lotte.getLottieStyle()) != null) {
                        repeatMode = lottieStyle.getRepeatMode();
                    }
                    LottieRepeatMode lottieRepeatMode = repeatMode;
                    boolean zI = i0Var2.i(egregiousCartHalfCardFragment);
                    Object objU = i0Var2.U();
                    int i5 = 3;
                    w0 w0Var = l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new in.swiggy.android.menupage.service.a(egregiousCartHalfCardFragment, i5);
                        i0Var2.t0(objU);
                    }
                    Function1 function1 = (Function1) objU;
                    boolean zI2 = i0Var2.i(egregiousCartHalfCardFragment) | i0Var2.i(egregiousCartComms);
                    Object objU2 = i0Var2.U();
                    if (zI2 || objU2 == w0Var) {
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        objU2 = new Function0() { // from class: in.swiggy.android.menupage.subpages.egrigiouscart.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                String title2;
                                String restaurantId;
                                String title3;
                                String restaurantId2;
                                String title4;
                                String restaurantId3;
                                String title5;
                                String restaurantId4;
                                int i6 = objArr2;
                                in.swiggy.android.feature.egregiouscart.b bVar = in.swiggy.android.feature.egregiouscart.b.f48645a;
                                String str = "";
                                EgregiousCartComms egregiousCartComms2 = egregiousCartComms;
                                EgregiousCartHalfCardFragment egregiousCartHalfCardFragment2 = egregiousCartHalfCardFragment;
                                switch (i6) {
                                    case 0:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU1 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title2 = egregiousCartComms2.getTitle()) == null) {
                                            title2 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId;
                                        }
                                        aVarU1.J3("click-dismiss-egregious-cart-pop-up", title2, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.u1().f48652c.setValue(new in.swiggy.android.commons.utils.l(bVar));
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                    case 1:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU2 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title3 = egregiousCartComms2.getTitle()) == null) {
                                            title3 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId2 = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId2;
                                        }
                                        aVarU2.J3("click-dismiss-egregious-cart-pop-up", title3, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.u1().f48652c.setValue(new in.swiggy.android.commons.utils.l(bVar));
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                    case 2:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU3 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title4 = egregiousCartComms2.getTitle()) == null) {
                                            title4 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId3 = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId3;
                                        }
                                        aVarU3.J3("click-view-cart-egregious-cart-pop-up", title4, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.u1().f48652c.setValue(new in.swiggy.android.commons.utils.l(bVar));
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                    default:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU4 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title5 = egregiousCartComms2.getTitle()) == null) {
                                            title5 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId4 = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId4;
                                        }
                                        aVarU4.J3("click-add-more-egregious-cart-pop-up", title5, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU2);
                    }
                    Function0 function0 = (Function0) objU2;
                    boolean zI3 = i0Var2.i(egregiousCartHalfCardFragment) | i0Var2.i(egregiousCartComms);
                    Object objU3 = i0Var2.U();
                    if (zI3 || objU3 == w0Var) {
                        objU3 = new Function0() { // from class: in.swiggy.android.menupage.subpages.egrigiouscart.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                String title2;
                                String restaurantId;
                                String title3;
                                String restaurantId2;
                                String title4;
                                String restaurantId3;
                                String title5;
                                String restaurantId4;
                                int i6 = i4;
                                in.swiggy.android.feature.egregiouscart.b bVar = in.swiggy.android.feature.egregiouscart.b.f48645a;
                                String str = "";
                                EgregiousCartComms egregiousCartComms2 = egregiousCartComms;
                                EgregiousCartHalfCardFragment egregiousCartHalfCardFragment2 = egregiousCartHalfCardFragment;
                                switch (i6) {
                                    case 0:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU1 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title2 = egregiousCartComms2.getTitle()) == null) {
                                            title2 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId;
                                        }
                                        aVarU1.J3("click-dismiss-egregious-cart-pop-up", title2, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.u1().f48652c.setValue(new in.swiggy.android.commons.utils.l(bVar));
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                    case 1:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU2 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title3 = egregiousCartComms2.getTitle()) == null) {
                                            title3 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId2 = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId2;
                                        }
                                        aVarU2.J3("click-dismiss-egregious-cart-pop-up", title3, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.u1().f48652c.setValue(new in.swiggy.android.commons.utils.l(bVar));
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                    case 2:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU3 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title4 = egregiousCartComms2.getTitle()) == null) {
                                            title4 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId3 = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId3;
                                        }
                                        aVarU3.J3("click-view-cart-egregious-cart-pop-up", title4, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.u1().f48652c.setValue(new in.swiggy.android.commons.utils.l(bVar));
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                    default:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU4 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title5 = egregiousCartComms2.getTitle()) == null) {
                                            title5 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId4 = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId4;
                                        }
                                        aVarU4.J3("click-add-more-egregious-cart-pop-up", title5, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU3);
                    }
                    Function0 function2 = (Function0) objU3;
                    boolean zI4 = i0Var2.i(egregiousCartHalfCardFragment) | i0Var2.i(egregiousCartComms);
                    Object objU4 = i0Var2.U();
                    if (zI4 || objU4 == w0Var) {
                        objU4 = new Function0() { // from class: in.swiggy.android.menupage.subpages.egrigiouscart.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                String title2;
                                String restaurantId;
                                String title3;
                                String restaurantId2;
                                String title4;
                                String restaurantId3;
                                String title5;
                                String restaurantId4;
                                int i6 = i3;
                                in.swiggy.android.feature.egregiouscart.b bVar = in.swiggy.android.feature.egregiouscart.b.f48645a;
                                String str = "";
                                EgregiousCartComms egregiousCartComms2 = egregiousCartComms;
                                EgregiousCartHalfCardFragment egregiousCartHalfCardFragment2 = egregiousCartHalfCardFragment;
                                switch (i6) {
                                    case 0:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU1 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title2 = egregiousCartComms2.getTitle()) == null) {
                                            title2 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId;
                                        }
                                        aVarU1.J3("click-dismiss-egregious-cart-pop-up", title2, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.u1().f48652c.setValue(new in.swiggy.android.commons.utils.l(bVar));
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                    case 1:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU2 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title3 = egregiousCartComms2.getTitle()) == null) {
                                            title3 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId2 = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId2;
                                        }
                                        aVarU2.J3("click-dismiss-egregious-cart-pop-up", title3, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.u1().f48652c.setValue(new in.swiggy.android.commons.utils.l(bVar));
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                    case 2:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU3 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title4 = egregiousCartComms2.getTitle()) == null) {
                                            title4 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId3 = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId3;
                                        }
                                        aVarU3.J3("click-view-cart-egregious-cart-pop-up", title4, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.u1().f48652c.setValue(new in.swiggy.android.commons.utils.l(bVar));
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                    default:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU4 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title5 = egregiousCartComms2.getTitle()) == null) {
                                            title5 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId4 = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId4;
                                        }
                                        aVarU4.J3("click-add-more-egregious-cart-pop-up", title5, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU4);
                    }
                    Function0 function3 = (Function0) objU4;
                    boolean zI5 = i0Var2.i(egregiousCartHalfCardFragment) | i0Var2.i(egregiousCartComms);
                    Object objU5 = i0Var2.U();
                    if (zI5 || objU5 == w0Var) {
                        final int i6 = 3;
                        objU5 = new Function0() { // from class: in.swiggy.android.menupage.subpages.egrigiouscart.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                String title2;
                                String restaurantId;
                                String title3;
                                String restaurantId2;
                                String title4;
                                String restaurantId3;
                                String title5;
                                String restaurantId4;
                                int i7 = i6;
                                in.swiggy.android.feature.egregiouscart.b bVar = in.swiggy.android.feature.egregiouscart.b.f48645a;
                                String str = "";
                                EgregiousCartComms egregiousCartComms2 = egregiousCartComms;
                                EgregiousCartHalfCardFragment egregiousCartHalfCardFragment2 = egregiousCartHalfCardFragment;
                                switch (i7) {
                                    case 0:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU1 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title2 = egregiousCartComms2.getTitle()) == null) {
                                            title2 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId;
                                        }
                                        aVarU1.J3("click-dismiss-egregious-cart-pop-up", title2, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.u1().f48652c.setValue(new in.swiggy.android.commons.utils.l(bVar));
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                    case 1:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU2 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title3 = egregiousCartComms2.getTitle()) == null) {
                                            title3 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId2 = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId2;
                                        }
                                        aVarU2.J3("click-dismiss-egregious-cart-pop-up", title3, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.u1().f48652c.setValue(new in.swiggy.android.commons.utils.l(bVar));
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                    case 2:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU3 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title4 = egregiousCartComms2.getTitle()) == null) {
                                            title4 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId3 = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId3;
                                        }
                                        aVarU3.J3("click-view-cart-egregious-cart-pop-up", title4, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.u1().f48652c.setValue(new in.swiggy.android.commons.utils.l(bVar));
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                    default:
                                        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU4 = egregiousCartHalfCardFragment2.u1();
                                        if (egregiousCartComms2 == null || (title5 = egregiousCartComms2.getTitle()) == null) {
                                            title5 = "";
                                        }
                                        if (egregiousCartComms2 != null && (restaurantId4 = egregiousCartComms2.getRestaurantId()) != null) {
                                            str = restaurantId4;
                                        }
                                        aVarU4.J3("click-add-more-egregious-cart-pop-up", title5, str);
                                        egregiousCartHalfCardFragment2.u1().K3(egregiousCartComms2 != null ? egregiousCartComms2.getSnoozeTillDays() : null);
                                        egregiousCartHalfCardFragment2.dismiss();
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU5);
                    }
                    in.swiggy.android.commons.utils.c.c(new in.swiggy.android.composer.feature.egregiouscart.data.a(title, buttonInfo, snoozeMessage, lottieUrl, numValueOf, lottieRepeatMode, function1, function0, function2, function3, (Function0) objU5), i0Var2, 8);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
