package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import in.juspay.hyperupi.commonLibrary.v18.CL18;
import in.juspay.hyperupi.commonLibraryUtils.CLInterface;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.npci.upi.security.services.CLServices;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10697a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f10699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f10700e;

    public /* synthetic */ e(c2 c2Var, c2 c2Var2, boolean z, androidx.collection.g gVar) {
        this.f10697a = 0;
        this.f10698c = c2Var;
        this.f10699d = c2Var2;
        this.b = z;
        this.f10700e = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3 A[DONT_INVERT] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        in.swiggy.android.feature.groupcart.c cVarP4;
        BusinessLine businessLineM0;
        int i2 = this.f10697a;
        boolean z2 = this.b;
        Object obj = this.f10700e;
        Object obj2 = this.f10699d;
        Object obj3 = this.f10698c;
        switch (i2) {
            case 0:
                r1.a(((c2) obj3).f10688c, ((c2) obj2).f10688c, z2, (androidx.collection.g) obj);
                break;
            case 1:
                Context context = (Context) obj3;
                com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) obj2;
                Bundle bundle = (Bundle) obj;
                context.getClass();
                bundle.getClass();
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.compose.foundation.contextmenu.j(z2, bundle, 4), 7);
                    com.moengage.pushbase.model.d dVarI = new com.moengage.pushbase.internal.d(tVar, 1).i(bundle);
                    String str = (String) dVarI.f24753a;
                    if (StringsKt.T(str)) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.p(6), 7);
                    } else if (androidx.appcompat.app.d0.A(dVarI, tVar) && z2) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.p(7), 7);
                    } else {
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(context, tVar);
                        if (aVar.F(str)) {
                            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a.E(new File(((String) aVar.f73383c) + IOUtils.DIR_SEPARATOR_UNIX + str));
                        }
                    }
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushbase.internal.p(8), 4);
                    return;
                }
                break;
            case 2:
                CL18.AnonymousClass1.serviceConnected$lambda$1((CL18) obj3, z2, (CLServices) obj2, (CLInterface.CLTask) obj);
                break;
            default:
                in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) obj3;
                in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.f) obj2;
                BusinessLine businessLine = (BusinessLine) obj;
                in.swiggy.android.mvvm.home.viewmodel.w wVarW = oVar.w();
                AppCompatActivity appCompatActivity = oVar.f57674a;
                if (wVarW != null) {
                    LinkedHashMap linkedHashMap = wVarW.C5;
                    if (((Boolean) oVar.T1.getF87262a()).booleanValue()) {
                        LifecycleOwner lifecycleOwnerC = oVar.b.c();
                        in.swiggy.android.bottombar.interfaces.d dVar = lifecycleOwnerC instanceof in.swiggy.android.bottombar.interfaces.d ? (in.swiggy.android.bottombar.interfaces.d) lifecycleOwnerC : null;
                        if (dVar == null || (businessLineM0 = dVar.m0()) == null) {
                            businessLineM0 = BusinessLine.Food;
                        }
                        if (businessLineM0 == fVar.getBusinessLine()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = true;
                    }
                    if (((in.swiggy.android.repositories.saveablecontexts.f) wVarW.b5()).G || wVarW.O5() || wVarW.u5().g() || (((cVarP4 = wVarW.P4()) != null && cVarP4.c()) || wVarW.C3.b || wVarW.D4 || in.swiggy.android.utils.w.f68107g)) {
                        if (!z2) {
                        }
                    } else if (!((Boolean) linkedHashMap.getOrDefault(businessLine != null ? businessLine.name() : null, Boolean.FALSE)).booleanValue()) {
                        oVar.n();
                        appCompatActivity.getClass();
                        if ((appCompatActivity.getSupportFragmentManager().findFragmentByTag("DynamicWidgetFragment") instanceof DynamicWidgetFragment) || !z) {
                            if (!z2) {
                            }
                        }
                    } else if (!z2) {
                    }
                    businessLine.getClass();
                    linkedHashMap.put(businessLine.name(), Boolean.TRUE);
                    oVar.n();
                    CardType cardType = fVar.getCardType();
                    BannerType bannerType = fVar.getBannerType();
                    String url = fVar.getUrl();
                    boolean dismissible = fVar.getDismissible();
                    PopUpWidgetCrossButtonPosition position = fVar.getPosition();
                    float aspectRatio = fVar.getAspectRatio();
                    float horizontalMargin = fVar.getHorizontalMargin();
                    String strC = kotlin.jvm.internal.m.t().c(fVar);
                    strC.getClass();
                    androidx.compose.ui.node.c1.a0(appCompatActivity, new in.swiggy.android.fragments.p004dynamicwidget.i(cardType, bannerType, url, dismissible, position, aspectRatio, horizontalMargin, strC, fVar.getCta(), Integer.valueOf(fVar.getAutoCloseTime()), fVar.getAutoDismiss(), fVar.getBackgroundTransparency(), fVar.getEntityId(), fVar.getEntityType(), fVar.getPage(), fVar.getFrequencyCapping(), fVar.getServerTimeStamp(), fVar.getBusinessLine(), fVar.getCardTransparency(), fVar.getLottieStyle(), fVar.getDynamicDataList(), fVar.getDynamicInfoV2(), fVar.getPopUpPeriodicFrequencyCap(), false, false, null, null, null, null, null, null, null, null, -8388608, 1), true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e(CL18 cl18, boolean z, CLServices cLServices, CLInterface.CLTask cLTask) {
        this.f10697a = 2;
        this.f10698c = cl18;
        this.b = z;
        this.f10699d = cLServices;
        this.f10700e = cLTask;
    }

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, boolean z, int i2) {
        this.f10697a = i2;
        this.f10698c = obj;
        this.f10699d = obj2;
        this.f10700e = obj3;
        this.b = z;
    }
}
