package androidx.navigation;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.h3;
import androidx.compose.animation.core.d1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import androidx.compose.ui.graphics.w0;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.android.dw.schema.properties.a2;
import com.swiggy.android.dw.schema.properties.j2;
import com.swiggy.android.dw.schema.properties.w1;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import in.swiggy.android.compose.screen.host.InputType;
import in.swiggy.android.compose.screen.host.RecipientType;
import in.swiggy.android.compose.screen.host.TextInput;
import in.swiggy.android.dagger.ea;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11078a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11079c;

    public /* synthetic */ p0(in.swiggy.android.compose.search.result.n0 n0Var, in.swiggy.android.compose.search.navigation.i0 i0Var, in.swiggy.android.compose.search.navigation.j0 j0Var) {
        this.f11078a = 26;
        this.b = n0Var;
        this.f11079c = i0Var;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x01ec  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        a0 a0VarC;
        in.swiggy.android.widget.compose.kit.f0 f0Var;
        in.swiggy.android.widget.compose.kit.h0 h0Var;
        in.swiggy.android.widget.compose.kit.f0 f0Var2;
        String str;
        String strConcat;
        int i2 = this.f11078a;
        int i3 = 9;
        int i4 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        boolean z = false;
        z = false;
        int i5 = 1;
        Object obj2 = this.f11079c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                s0 s0Var = (s0) obj3;
                h0 h0Var2 = (h0) obj2;
                l lVar = (l) obj;
                lVar.getClass();
                a0 a0Var = lVar.b;
                androidx.navigation.internal.c cVar = lVar.f11055h;
                if (a0Var == null) {
                    a0Var = null;
                }
                if (a0Var == null || (a0VarC = s0Var.c(a0Var, cVar.a(), h0Var2)) == null) {
                    return null;
                }
                return a0VarC.equals(a0Var) ? lVar : s0Var.b().b(a0VarC, a0VarC.a(cVar.a()));
            case 1:
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
                c0Var.getClass();
                ((com.swiggy.android.dw.renderer.compose.behaviour.d) obj3).f25482a = c0Var;
                ((Function1) obj2).invoke(c0Var);
                return Unit.f87273a;
            case 2:
                androidx.compose.ui.layout.c0 c0Var2 = (androidx.compose.ui.layout.c0) obj;
                c0Var2.getClass();
                ((s2) ((g1) obj3)).j((int) (c0Var2.g() & 4294967295L));
                ((s2) ((g1) obj2)).j((int) (c0Var2.g() >> 32));
                return Unit.f87273a;
            case 3:
                h3 h3Var = (h3) obj3;
                com.swiggy.android.dw.renderer.view.utils.e eVar = (com.swiggy.android.dw.renderer.view.utils.e) obj2;
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    ArrayList arrayList = (ArrayList) h3Var.f713f;
                    int i6 = eVar.f25825a;
                    a2 a2Var = eVar.f25826c;
                    int i7 = eVar.b;
                    w1 w1Var = (w1) a2Var;
                    float f2 = w1Var.b.b * Resources.getSystem().getDisplayMetrics().density;
                    j2 j2Var = w1Var.b;
                    arrayList.add(new com.swiggy.android.dw.renderer.view.utils.a(drawable, i6, i7, f2, j2Var.f26194c, j2Var.f26195d * Resources.getSystem().getDisplayMetrics().density));
                }
                if (((AtomicInteger) h3Var.f714g).decrementAndGet() == 0) {
                    ((com.swiggy.android.dw.renderer.view.h) h3Var.b).getClass();
                    ((com.swiggy.android.dw.renderer.view.ui.view.j) h3Var.f709a).post(new com.appsflyer.internal.i(h3Var, 23));
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.address.v5.ui.k kVar = (in.swiggy.address.v5.ui.k) obj3;
                in.swiggy.address.v5.actionHandler.a aVar = (in.swiggy.address.v5.actionHandler.a) obj2;
                androidx.compose.foundation.lazy.l lVar2 = (androidx.compose.foundation.lazy.l) obj;
                lVar2.getClass();
                List list = kVar.f29063g;
                lVar2.n(list.size(), new androidx.compose.runtime.s0(i3, new com.mixpanel.android.sessionreplay.models.a(26), list), new in.swiggy.address.ui.editaddressV2.j(list, i4), new androidx.compose.runtime.internal.f(new in.swiggy.address.ui.editaddressV2.k(list, kVar, aVar, i5), true, 802480018));
                if (kVar.f29065i) {
                    if (kVar.f29064h == null && kVar.f29066j) {
                        z = true;
                    }
                    androidx.compose.foundation.lazy.l.m(lVar2, null, new androidx.compose.runtime.internal.f(new androidx.compose.foundation.text.selection.h(z, aVar, 3), true, -897043054), 3);
                }
                return Unit.f87273a;
            case 5:
                LifecycleOwner lifecycleOwner = (LifecycleOwner) obj3;
                ((androidx.compose.runtime.d0) obj).getClass();
                in.swiggy.address.v5.utils.d dVar = new in.swiggy.address.v5.utils.d((Function2) obj2, z ? 1 : 0);
                lifecycleOwner.getLifecycle().addObserver(dVar);
                return new androidx.activity.compose.l(10, lifecycleOwner, dVar);
            case 6:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj3;
                MenuItem menuItem = (MenuItem) obj2;
                String str2 = (String) obj;
                str2.getClass();
                if (!"INVALID".equalsIgnoreCase(str2)) {
                    Map map = (Map) ref$ObjectRef.f87429a;
                    Double d2 = menuItem.mFinalPrice;
                    d2.getClass();
                    double dDoubleValue = d2.doubleValue();
                    double d3 = menuItem.mPrice;
                    LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    linkedHashMap.put(PaymentConstants.OFFER_APPLIED, lowerCase);
                    linkedHashMap.put("shown_price", String.valueOf(dDoubleValue));
                    linkedHashMap.put("actual_price", String.valueOf(d3));
                    ref$ObjectRef.f87429a = linkedHashMap;
                }
                return Unit.f87273a;
            case 7:
                com.google.android.play.core.appupdate.a aVar2 = (com.google.android.play.core.appupdate.a) obj;
                aVar2.getClass();
                ((in.swiggy.android.apputils.appUpdate.e) obj3).f30284a.b(aVar2, (Activity) obj2, com.google.android.play.core.appupdate.m.b(1).a());
                return Unit.f87273a;
            case 8:
                Integer num = (Integer) obj;
                num.getClass();
                ((Function2) obj3).invoke(num, ((in.swiggy.android.atlas.polygon.b) obj2).b.a());
                return Unit.f87273a;
            case 9:
                ((com.google.android.gms.maps.model.e) obj).getClass();
                ((Function1) obj3).invoke(((in.swiggy.android.atlas.tower.b) obj2).f30491a);
                return Boolean.TRUE;
            case 10:
                BottomBarInfo bottomBarInfo = (BottomBarInfo) obj3;
                kotlin.jvm.functions.c cVar2 = (kotlin.jvm.functions.c) obj2;
                Integer num2 = (Integer) obj;
                num2.getClass();
                String link = bottomBarInfo.getCta().getLink();
                if (link != null) {
                    cVar2.invoke(link, num2, bottomBarInfo);
                }
                return Unit.f87273a;
            case 11:
                androidx.sqlite.a aVar3 = (androidx.sqlite.a) obj;
                aVar3.getClass();
                return Long.valueOf(((in.swiggy.android.cappingsdk.data.dao.d) obj3).b.h(aVar3, (in.swiggy.android.cappingsdk.data.entity.a) obj2));
            case 12:
                AnalyticsData analyticsData = (AnalyticsData) obj3;
                androidx.camera.core.imagecapture.k kVar2 = (androidx.camera.core.imagecapture.k) obj2;
                Function0 function0 = (Function0) obj;
                function0.getClass();
                if (((Boolean) function0.invoke()).booleanValue() && analyticsData != null) {
                    Integer position = analyticsData.getPosition();
                    kVar2.E(analyticsData, position != null ? position.intValue() : 9999, true);
                }
                return Unit.f87273a;
            case 13:
                androidx.camera.core.imagecapture.k kVar3 = (androidx.camera.core.imagecapture.k) obj3;
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj2;
                Function0 function1 = (Function0) obj;
                function1.getClass();
                if (((Boolean) function1.invoke()).booleanValue()) {
                    in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) kVar3.f1367e;
                    String strU = eVar2.u();
                    aVar4.a(aVar4.f(9999, "explore", "impression-one-benefit-tool-tip", "-", strU == null ? "" : strU));
                }
                return Unit.f87273a;
            case 14:
                in.swiggy.android.commonapp.search.compose.result.veg.b bVar = (in.swiggy.android.commonapp.search.compose.result.veg.b) obj3;
                in.swiggy.android.accounts.fragmentservices.impl.e eVar3 = (in.swiggy.android.accounts.fragmentservices.impl.e) obj2;
                String str3 = (String) obj;
                str3.getClass();
                in.swiggy.android.clusterwidget.usecase.a aVar5 = bVar.f31706f;
                if (bVar.e(eVar3)) {
                    aVar5.d(str3);
                    bVar.f31708h.f(Intrinsics.e(aVar5.f31294e, "pureveg") ? VegModeToggleState.PURE_VEG : VegModeToggleState.VEG);
                    bVar.s(eVar3);
                }
                return Unit.f87273a;
            case 15:
                int iIntValue = ((in.swiggy.android.commonapp.search.compose.suggestion.q) obj3).f31799e + ((Integer) obj).intValue();
                return new in.swiggy.android.widget.compose.kit.h(iIntValue, iIntValue + 1, ((in.swiggy.android.commonapp.search.compose.suggestion.j) obj2).b.f31750c, false, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33554424);
            case 16:
                ArrayList arrayList2 = (ArrayList) obj3;
                in.swiggy.android.widget.compose.kit.h0 h0Var3 = (in.swiggy.android.widget.compose.kit.h0) obj2;
                in.swiggy.android.widget.compose.kit.b bVar2 = (in.swiggy.android.widget.compose.kit.b) obj;
                bVar2.getClass();
                boolean z2 = bVar2 instanceof in.swiggy.android.commonapp.search.compose.suggestion.i;
                in.swiggy.android.widget.label.compose.g gVar = in.swiggy.android.widget.label.compose.g.f74587a;
                if (z2) {
                    Pair pair = (Pair) CollectionsKt.W(((in.swiggy.android.commonapp.search.compose.suggestion.i) bVar2).f31779a, arrayList2);
                    if (pair != null && (h0Var = (in.swiggy.android.widget.compose.kit.h0) pair.f87263a) != null && (f0Var2 = h0Var.t) != null) {
                        f0Var2.invoke(gVar);
                    }
                } else if (bVar2.equals(in.swiggy.android.commonapp.search.compose.suggestion.h.f31778a) && h0Var3 != null && (f0Var = h0Var3.t) != null) {
                    f0Var.invoke(gVar);
                }
                return Unit.f87273a;
            case 17:
                Activity activity = (Activity) obj3;
                in.swiggy.android.permission.d dVar2 = (in.swiggy.android.permission.d) obj2;
                Function1 function2 = (Function1) obj;
                function2.getClass();
                AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                if (appCompatActivity != null) {
                    dVar2.h();
                    MutableLiveData mutableLiveData = dVar2.f62156f;
                    mutableLiveData.removeObservers(appCompatActivity);
                    dVar2.f62154d.invoke();
                    mutableLiveData.observe(appCompatActivity, new in.swiggy.android.activities.l(i5, new d1(21, function2)));
                } else {
                    function2.invoke(Boolean.FALSE);
                }
                return Unit.f87273a;
            case 18:
                androidx.sqlite.a aVar6 = (androidx.sqlite.a) obj;
                aVar6.getClass();
                return Long.valueOf(((in.swiggy.android.commons.room.c) obj3).b.h(aVar6, (in.swiggy.android.commons.room.a) obj2));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                String str4 = (String) obj3;
                in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j jVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j) obj2;
                in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar3 = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) obj;
                bVar3.getClass();
                StringBuilder sb = new StringBuilder();
                int length = str4.length();
                for (int i8 = 0; i8 < length; i8++) {
                    char cCharAt = str4.charAt(i8);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String string = sb.toString();
                jVar.getClass();
                String strT3 = in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.T3(string);
                return in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b.a(bVar3, null, null, string, strT3, strT3 != null && string.length() > 0, null, null, false, null, null, false, null, null, false, false, null, 130959);
            case 20:
                RecipientType recipientType = (RecipientType) obj3;
                in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j jVar2 = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j) obj2;
                in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar4 = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) obj;
                bVar4.getClass();
                RecipientType recipientType2 = bVar4.f33347c;
                String strB = bVar4.f33355k;
                String strD = bVar4.f33349e;
                CustomizeItemWidget customizeItemWidget = bVar4.f33346a;
                Object[] objArr3 = recipientType != recipientType2;
                Object[] objArr4 = customizeItemWidget.a(recipientType) != null ? 1 : 0;
                if (recipientType != RecipientType.MYSELF || objArr4 == 0) {
                    String strD2 = ((in.swiggy.android.repositories.saveablecontexts.f) jVar2.f33367g).D();
                    if (strD2 == null) {
                        strD2 = "";
                    }
                    if (strD.equals(strD2)) {
                        strD = "";
                    }
                } else {
                    strD = ((in.swiggy.android.repositories.saveablecontexts.f) jVar2.f33367g).D();
                    if (strD == null) {
                        strD = "";
                    }
                }
                List listC = customizeItemWidget.c(recipientType);
                if ((listC instanceof Collection) && listC.isEmpty()) {
                    str = strB;
                } else {
                    Iterator it = listC.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((TextInput) it.next()).f34601c == InputType.SENDER_NAME) {
                                if (StringsKt.T(strB) && (strB = ((in.swiggy.android.repositories.saveablecontexts.f) jVar2.f33367g).B()) == null) {
                                    str = "";
                                }
                            }
                        }
                        str = strB;
                    }
                }
                return in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b.a(bVar4, null, recipientType, strD, null, false, objArr3 == true ? "" : bVar4.f33352h, null, false, str, null, false, null, null, false, false, null, 122891);
            case 21:
                in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h hVar = (in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h) obj3;
                in.swiggy.android.compose.navigation.e eVar4 = (in.swiggy.android.compose.navigation.e) obj2;
                String strK = (String) obj;
                strK.getClass();
                if (kotlin.text.x.x(strK, "swiggy://support", false)) {
                    hVar.getClass();
                    Uri uri = Uri.parse(strK);
                    String queryParameter = uri.getQueryParameter("ordId");
                    if (queryParameter == null) {
                        queryParameter = uri.getQueryParameter("orderId");
                    }
                    in.swiggy.android.feature.web.a aVar7 = (in.swiggy.android.feature.web.a) hVar.f33477j;
                    if (queryParameter != null) {
                        strConcat = androidx.camera.camera2.internal.l.o(aVar7.q, queryParameter);
                    } else {
                        androidx.compose.foundation.text.input.internal.n nVar = aVar7.f50666m;
                        kotlin.reflect.k kVar4 = in.swiggy.android.feature.web.a.O[0];
                        nVar.getClass();
                        kVar4.getClass();
                        in.swiggy.android.differentialapps.b bVar5 = (in.swiggy.android.differentialapps.b) nVar.f4810c;
                        String str5 = (String) nVar.b;
                        ((in.swiggy.android.differentialapps.c) bVar5).getClass();
                        strConcat = str5.concat("/support");
                    }
                    strK = defpackage.w.k("swiggy://webviewV2?webview_url=", Uri.encode(strConcat));
                }
                eVar4.a(new in.swiggy.android.compose.navigation.kit.a(strK));
                return Unit.f87273a;
            case 22:
                androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                c0Var3.getClass();
                ((s2) ((g1) obj2)).j((int) (c0Var3.g() & 4294967295L));
                ((Function1) obj3).invoke(Integer.valueOf((int) (c0Var3.g() & 4294967295L)));
                return Unit.f87273a;
            case 23:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.G(((Number) ((androidx.compose.animation.core.b) obj3).d()).floatValue() * ((s2) ((g1) obj2)).i());
                return Unit.f87273a;
            case 24:
                in.swiggy.android.compose.search.cart.h hVar2 = (in.swiggy.android.compose.search.cart.h) obj3;
                String str6 = (String) obj;
                str6.getClass();
                kotlinx.coroutines.flow.q0 q0Var = hVar2.f36037i;
                q0Var.l(null, in.swiggy.android.compose.search.cart.e.a((in.swiggy.android.compose.search.cart.e) q0Var.getValue(), 6));
                ICartServiceProvider iCartServiceProvider = hVar2.f36030a;
                String strG0 = ((in.swiggy.android.repositories.cart.interfaces.cart.a) obj2).g0();
                strG0.getClass();
                iCartServiceProvider.clearFoodCart(new CartServiceProviderContext(strG0, objArr2 == true ? 1 : 0, i4, objArr == true ? 1 : 0));
                hVar2.f36034f.getClass();
                hVar2.c(str6, "yes", false);
                return Unit.f87273a;
            case 25:
                in.swiggy.android.compose.search.navigation.a0 a0Var2 = (in.swiggy.android.compose.search.navigation.a0) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                a0Var2.getClass();
                return new androidx.activity.compose.e(((in.swiggy.android.compose.search.state.l) obj3).p0.b(a0Var2), i3);
            case 26:
                in.swiggy.android.compose.search.result.n0 n0Var = (in.swiggy.android.compose.search.result.n0) obj3;
                in.swiggy.android.compose.search.navigation.i0 i0Var = (in.swiggy.android.compose.search.navigation.i0) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                i0Var.getClass();
                in.swiggy.android.commonapp.search.compose.result.r rVarB = n0Var.w.b(i0Var);
                ea eaVar = n0Var.f36933g;
                eaVar.getClass();
                in.swiggy.android.commonapp.search.compose.result.i iVar = eaVar.f39568a;
                if (iVar.b) {
                    defpackage.e.f("Result UI ports already released");
                    return null;
                }
                in.swiggy.android.commonapp.navigator.d dVar3 = new in.swiggy.android.commonapp.navigator.d(i5);
                iVar.f31567a = dVar3;
                return new androidx.activity.compose.l(11, new in.swiggy.android.commonapp.search.compose.result.h(z ? 1 : 0, iVar, dVar3), rVarB);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.compose.search.result.filters.i0 i0Var2 = (in.swiggy.android.compose.search.result.filters.i0) obj3;
                in.swiggy.android.compose.search.result.m mVar = (in.swiggy.android.compose.search.result.m) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (i0Var2 != null && mVar.C(i0Var2)) {
                    i0Var2.d(in.swiggy.android.compose.search.result.filters.h0.a((in.swiggy.android.compose.search.result.filters.h0) i0Var2.f36747i.f87960a.getValue(), null, null, null, null, null, null, null, zBooleanValue, 511));
                }
                return Unit.f87273a;
            case 28:
                in.swiggy.android.compose.search.result.m mVar2 = (in.swiggy.android.compose.search.result.m) obj3;
                String str7 = (String) obj;
                str7.getClass();
                in.swiggy.android.compose.cartcrouton.f fVar = new in.swiggy.android.compose.cartcrouton.f((in.swiggy.android.compose.search.result.h) obj2, 8);
                mVar2.getClass();
                return new in.swiggy.android.compose.search.result.l(fVar, mVar2, str7);
            default:
                in.swiggy.android.compose.search.result.m mVar3 = (in.swiggy.android.compose.search.result.m) obj3;
                com.moengage.richnotification.internal.builder.b bVar6 = new com.moengage.richnotification.internal.builder.b((Ref$ObjectRef) obj2, i4);
                mVar3.getClass();
                return new in.swiggy.android.compose.search.result.l(bVar6, mVar3, (String) obj);
        }
    }

    public /* synthetic */ p0(int i2, Object obj, Object obj2) {
        this.f11078a = i2;
        this.b = obj;
        this.f11079c = obj2;
    }
}
