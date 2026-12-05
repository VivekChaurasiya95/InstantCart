package in.swiggy.android.web.intentChooser;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.view.t;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.snapshots.q;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.t0;
import androidx.compose.ui.layout.y1;
import androidx.compose.ui.layout.z1;
import androidx.databinding.ObservableArrayList;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.ts.d0;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.gms.measurement.internal.i3;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.i;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.play.core.review.internal.j;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.Typography;
import com.swiggy.android.dw.schema.properties.c6;
import com.swiggy.android.dw.schema.properties.x5;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.clusterwidget.k;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.AssetType;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.rive.g;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Offer;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.dls.componentkit.basecrouton.models.f0;
import in.swiggy.dls.do_component_kit.databinding.s;
import io.reactivex.u;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.camera.core.impl.utils.futures.c, y1, com.google.android.exoplayer2.text.f, OnCompleteListener, com.swiggy.android.dw.schema.mutator.a, g, in.swiggy.android.commonsui.ui.fragment.f, in.swiggy.android.dls.imageloading.f, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68556a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f68557c;

    public b(int i2) {
        this.f68556a = i2;
        switch (i2) {
            case 12:
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                this.b = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
                byte[] bArr = new byte[128];
                this.f68557c = bArr;
                int i3 = 0;
                for (int i4 = 0; i4 < 128; i4++) {
                    bArr[i4] = -1;
                }
                while (true) {
                    byte[] bArr2 = (byte[]) this.b;
                    if (i3 >= bArr2.length) {
                        bArr[65] = bArr[97];
                        bArr[66] = bArr[98];
                        bArr[67] = bArr[99];
                        bArr[68] = bArr[100];
                        bArr[69] = bArr[101];
                        bArr[70] = bArr[102];
                    } else {
                        bArr[bArr2[i3]] = (byte) i3;
                        i3++;
                    }
                    break;
                }
                break;
            default:
                this.b = "";
                this.f68557c = new ArrayList();
                break;
        }
    }

    public static LinkedHashMap d(DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData, Map map) {
        boolean z;
        TextInfoV2 text;
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        linkedHashMap.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, dineoutRestaurantSmallTileData.getId());
        linkedHashMap.put("rating", dineoutRestaurantSmallTileData.getRating());
        List<Media> mediaFiles = dineoutRestaurantSmallTileData.getMediaFiles();
        boolean z2 = true;
        if (!(mediaFiles instanceof Collection) || !mediaFiles.isEmpty()) {
            Iterator<T> it = mediaFiles.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (x.q(((Media) it.next()).getType(), "VIDEO", true)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        List<Media> mediaFiles2 = dineoutRestaurantSmallTileData.getMediaFiles();
        if (!(mediaFiles2 instanceof Collection) || !mediaFiles2.isEmpty()) {
            Iterator<T> it2 = mediaFiles2.iterator();
            do {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                }
            } while (!x.q(((Media) it2.next()).getType(), "IMAGE", true));
        } else {
            z2 = false;
            break;
        }
        linkedHashMap.put("is_image", (!z2 || z) ? "0" : "1");
        linkedHashMap.put("is_video", z ? "1" : "0");
        Offer offer = (Offer) CollectionsKt.firstOrNull(dineoutRestaurantSmallTileData.getOffers());
        String strE = (offer == null || (text = offer.getText()) == null) ? null : text.getTitle();
        if (strE == null) {
            strE = "";
        }
        linkedHashMap.put("offer_description", strE);
        linkedHashMap.putIfAbsent("highlight_tag", "");
        linkedHashMap.putIfAbsent("growth_tag", "");
        linkedHashMap.putIfAbsent("offer_count", "");
        linkedHashMap.putIfAbsent(FeeDetail.FEE_TYPE_LONG_DISTANCE, "");
        return linkedHashMap;
    }

    public static boolean t(char c2) {
        return c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == ' ';
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031  */
    public void A(DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity, int i2) {
        String screenName;
        String impressionObjectName;
        String id;
        Integer position;
        dineoutRestaurantSmallTileEntity.getClass();
        AnalyticsData analyticsData = dineoutRestaurantSmallTileEntity.getAnalyticsData();
        DineoutRestaurantSmallTileData data = dineoutRestaurantSmallTileEntity.getData();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) this.b;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "DO-Home";
        }
        String str = screenName;
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            impressionObjectName = "impression-rx";
        } else {
            if (StringsKt.T(impressionObjectName)) {
                impressionObjectName = null;
            }
            if (impressionObjectName == null) {
                impressionObjectName = "impression-rx";
            }
        }
        if (analyticsData == null || (id = analyticsData.getValue()) == null) {
            id = data.getId();
        }
        if (analyticsData != null && (position = analyticsData.getPosition()) != null) {
            i2 = position.intValue();
        }
        ((in.swiggy.android.analytics.interfaces.a) this.b).a(aVar.s(str, impressionObjectName, id, i2, analyticsData != null ? analyticsData.getContext() : null, d(data, analyticsData != null ? analyticsData.getExtraData() : null)));
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        switch (this.f68556a) {
            case 20:
                ((in.swiggy.android.mxn.feature.floatingwidget.viewmodel.d) this.b).a(AssetType.IMAGE, (String) this.f68557c, new in.swiggy.android.commonsui.utils.c(null));
                break;
            case 24:
                Integer num = ((f0) this.b).f80024e;
                if (num != null) {
                    ((ShapeableImageView) this.f68557c).setImageResource(num.intValue());
                }
                break;
            default:
                int i2 = ((in.swiggy.dls.do_component_kit.vouchercard.datamodel.a) this.b).r;
                if (i2 != 0) {
                    ((s) this.f68557c).K.setImageResource(i2);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0085 A[PHI: r10
  0x0085: PHI (r10v10 java.lang.Integer) = (r10v1 java.lang.Integer), (r10v12 java.lang.Integer) binds: [B:45:0x0092, B:40:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // in.swiggy.android.rive.g
    public void Q(RiveEventAction riveEventAction) {
        Map<String, String> extraData;
        String screenName;
        String clickObjectName;
        String value;
        Integer position;
        int iIntValue;
        int i2;
        String str;
        String type;
        String context;
        k kVar = (k) this.b;
        AnalyticsData analyticsData = ((in.swiggy.android.clusterwidget.datamodel.d) this.f68557c).f31149c;
        String str2 = kVar.x1;
        String str3 = kVar.f31199h;
        AnalyticsData analytics = riveEventAction.getAnalytics();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kVar.M0(analyticsData));
        if (analytics == null || (extraData = analytics.getExtraData()) == null) {
            extraData = analyticsData != null ? analyticsData.getExtraData() : null;
            if (extraData == null) {
                extraData = p0.c();
            }
        }
        linkedHashMap.putAll(extraData);
        kVar.K0(linkedHashMap);
        if (kVar.A) {
            linkedHashMap.put("motionSensorEnabled", "true");
        }
        in.swiggy.android.analytics.interfaces.a aVar = kVar.f31197f;
        if (analytics == null || (screenName = analytics.getScreenName()) == null) {
            screenName = analyticsData != null ? analyticsData.getScreenName() : str3;
        }
        if (analytics == null || (clickObjectName = analytics.getClickObjectName()) == null) {
            clickObjectName = analyticsData != null ? analyticsData.getClickObjectName() : null;
            if (clickObjectName == null) {
                clickObjectName = "-";
            }
        }
        if (analytics == null || (value = analytics.getValue()) == null) {
            value = analyticsData != null ? analyticsData.getValue() : null;
            if (value == null) {
                value = str2;
            }
        }
        if (analytics == null || (position = analytics.getPosition()) == null) {
            position = analyticsData != null ? analyticsData.getPosition() : null;
            if (position != null) {
                iIntValue = position.intValue();
            } else {
                iIntValue = 9999;
            }
        } else {
            iIntValue = position.intValue();
        }
        if (analytics == null || (context = analytics.getContext()) == null) {
            String context2 = analyticsData != null ? analyticsData.getContext() : null;
            if (context2 == null) {
                int i3 = iIntValue;
                str = "-";
                i2 = i3;
            } else {
                i2 = iIntValue;
                str = context2;
            }
        } else {
            i2 = iIntValue;
            str = context;
        }
        kVar.f31197f.d(aVar.s(screenName, clickObjectName, value, i2, str, linkedHashMap));
        CTA action = riveEventAction.getAction();
        if (action == null || (type = action.getType()) == null) {
            return;
        }
        String str4 = !StringsKt.T(type) ? type : null;
        if (str4 != null) {
            dagger.a aVar2 = kVar.u;
            if (aVar2 == null) {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
            in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar2.get();
            CTA action2 = riveEventAction.getAction();
            String link = action2 != null ? action2.getLink() : null;
            HashMap map = new HashMap();
            BusinessLine businessLine = BusinessLine.Instamart;
            ArrayList arrayList = new ArrayList();
            businessLine.getClass();
            HashMap map2 = new HashMap();
            map2.putAll(linkedHashMap);
            if (str3 != null) {
                map2.put("screenName", str3);
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            map2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
            map2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
            map2.remove("requestId");
            map2.remove("bl");
            map2.remove("storeId");
            arrayList2.add(map2);
            kVar2.r(str4, link, map, arrayList2, p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str2), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, kVar.e1)));
        }
    }

    public com.google.android.datatransport.runtime.firebase.transport.d a() {
        return new com.google.android.datatransport.runtime.firebase.transport.d((String) this.b, Collections.unmodifiableList((List) this.f68557c));
    }

    @Override // androidx.compose.ui.layout.y1
    public z1 apply() {
        t0 t0Var = (t0) this.b;
        m0 m0VarS = s();
        if (m0VarS != null) {
            t0Var.d(m0VarS, false);
        }
        return t0Var.f(this.f68557c);
    }

    @Override // androidx.compose.ui.layout.y1
    public boolean b() {
        r1 r1Var;
        m0 m0VarS = s();
        if (m0VarS == null || (r1Var = m0VarS.f7666f) == null) {
            return true;
        }
        return r1Var.e();
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        Context applicationContext;
        ((in.swiggy.android.discovery.permissions.pushnotification.d) this.b).f42298d.invoke();
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f68557c;
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts(Constants.PACKAGE_DIR_NAME, (appCompatActivity == null || (applicationContext = appCompatActivity.getApplicationContext()) == null) ? null : applicationContext.getPackageName(), null));
        if (appCompatActivity != null) {
            try {
                appCompatActivity.startActivityForResult(intent, 101);
            } catch (Throwable th) {
                w.l(in.swiggy.android.discovery.permissions.pushnotification.d.f42295m, th);
            }
        }
    }

    @Override // androidx.compose.ui.layout.y1
    public void cancel() {
        m0 m0VarS = s();
        if ((m0VarS != null ? m0VarS.f7666f : null) != null) {
            t0.c((t0) this.b, this.f68557c);
        }
    }

    public ICartService f(Restaurant restaurant) {
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.b;
        String str = restaurant != null ? restaurant.mId : null;
        if (str == null) {
            str = "";
        }
        return CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str);
    }

    @Override // com.google.android.exoplayer2.text.f
    public int g(long j2) {
        long[] jArr = (long[]) this.f68557c;
        int iB = com.google.android.exoplayer2.util.x.b(jArr, j2, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public void h(long j2, com.bumptech.glide.util.a aVar) {
        if (aVar.a() < 9) {
            return;
        }
        int iD = aVar.d();
        int iD2 = aVar.d();
        int iQ = aVar.q();
        if (iD == 434 && iD2 == 1195456820 && iQ == 3) {
            in.swiggy.android.foodcartcommons.services.c.l(j2, aVar, (v[]) this.f68557c);
        }
    }

    public void i(l lVar, d0 d0Var) {
        v[] vVarArr = (v[]) this.f68557c;
        for (int i2 = 0; i2 < vVarArr.length; i2++) {
            d0Var.a();
            d0Var.b();
            v vVarY = lVar.y(d0Var.f17579c, 3);
            o0 o0Var = (o0) ((List) this.b).get(i2);
            String str = o0Var.f18089l;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.c.f(z, strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "));
            n0 n0Var = new n0();
            d0Var.b();
            n0Var.f18058a = (String) d0Var.f17581e;
            n0Var.f18067k = str;
            n0Var.f18060d = o0Var.f18081d;
            n0Var.f18059c = o0Var.f18080c;
            n0Var.C = o0Var.D;
            n0Var.f18069m = o0Var.n;
            vVarY.b(new o0(n0Var));
            vVarArr[i2] = vVarY;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        switch (this.f68556a) {
            case 20:
                ((in.swiggy.android.mxn.feature.floatingwidget.viewmodel.d) this.b).a(AssetType.IMAGE, (String) this.f68557c, in.swiggy.android.commonsui.utils.e.f32599d);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.text.f
    public List k(long j2) {
        com.google.android.exoplayer2.text.b bVar;
        int iE = com.google.android.exoplayer2.util.x.e((long[]) this.f68557c, j2, false);
        return (iE == -1 || (bVar = ((com.google.android.exoplayer2.text.b[]) this.b)[iE]) == com.google.android.exoplayer2.text.b.r) ? Collections.EMPTY_LIST : Collections.singletonList(bVar);
    }

    @Override // in.swiggy.android.rive.g
    public void l() {
        k kVar = (k) this.b;
        AnalyticsData analyticsData = ((in.swiggy.android.clusterwidget.datamodel.d) this.f68557c).f31149c;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kVar.M0(analyticsData));
        linkedHashMap.put("rive_tap", "true");
        if (kVar.A) {
            linkedHashMap.put("motionSensorEnabled", "true");
        }
        kVar.m1(analyticsData, linkedHashMap);
    }

    @Override // androidx.compose.ui.layout.y1
    public boolean m(androidx.camera.camera2.interop.d dVar) {
        m0 m0VarS = s();
        r1 r1Var = m0VarS != null ? m0VarS.f7666f : null;
        if (r1Var == null || r1Var.e()) {
            return true;
        }
        androidx.compose.runtime.snapshots.f fVarD = q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = q.g(fVarD);
        try {
            boolean zI = r1Var.i(dVar);
            q.j(fVarD, fVarG, function1E);
            return zI;
        } catch (Throwable th) {
            try {
                m0VarS.getClass();
                throw th;
            } catch (Throwable th2) {
                q.j(fVarD, fVarG, function1E);
                throw th2;
            }
        }
    }

    @Override // in.swiggy.android.rive.g
    public void n() {
        String type;
        k kVar = (k) this.b;
        in.swiggy.android.clusterwidget.datamodel.d dVar = (in.swiggy.android.clusterwidget.datamodel.d) this.f68557c;
        CTA cta = dVar.b;
        AnalyticsData analyticsData = dVar.f31149c;
        LinkedHashMap linkedHashMapM0 = kVar.M0(analyticsData);
        kVar.m1(analyticsData, linkedHashMapM0);
        if (cta == null || (type = cta.getType()) == null) {
            return;
        }
        String str = !StringsKt.T(type) ? type : null;
        if (str != null) {
            dagger.a aVar = kVar.u;
            if (aVar == null) {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
            in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar.get();
            String link = cta.getLink();
            HashMap map = new HashMap();
            BusinessLine businessLine = BusinessLine.Instamart;
            ArrayList arrayList = new ArrayList();
            String str2 = kVar.f31199h;
            businessLine.getClass();
            HashMap map2 = new HashMap();
            map2.putAll(linkedHashMapM0);
            if (str2 != null) {
                map2.put("screenName", str2);
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            map2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
            map2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
            map2.remove("requestId");
            map2.remove("bl");
            map2.remove("storeId");
            arrayList2.add(map2);
            kVar2.r(str, link, map, arrayList2, p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, kVar.x1), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, kVar.e1)));
        }
    }

    @Override // com.google.android.exoplayer2.text.f
    public long o(int i2) {
        long[] jArr = (long[]) this.f68557c;
        com.google.android.exoplayer2.util.c.e(i2 >= 0);
        com.google.android.exoplayer2.util.c.e(i2 < jArr.length);
        return jArr[i2];
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        j jVar = (j) this.b;
        i iVar = (i) this.f68557c;
        synchronized (jVar.f22740f) {
            jVar.f22739e.remove(iVar);
        }
    }

    @Override // io.reactivex.u
    public void onError(Throwable th) {
        ((u) this.b).onError(th);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onFailure(Throwable th) {
        throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
    }

    @Override // io.reactivex.u
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        ((u) this.b).onSubscribe(bVar);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onSuccess(Object obj) {
        switch (this.f68556a) {
            case 2:
                in.swiggy.android.feature.logout.a.o(((androidx.camera.core.j) obj).f1689a != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                in.swiggy.android.instamart_widgets.di.b.s("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                ((SurfaceTexture) this.b).release();
                t tVar = ((androidx.camera.view.s) this.f68557c).f2027a;
                if (tVar.f2033j != null) {
                    tVar.f2033j = null;
                }
                break;
            default:
                u uVar = (u) this.b;
                try {
                    ((in.swiggy.android.feature.collection.compose.d) ((io.reactivex.internal.operators.single.a) this.f68557c).f86760c).accept(obj);
                    uVar.onSuccess(obj);
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    uVar.onError(th);
                }
                break;
        }
    }

    public void p(ByteArrayOutputStream byteArrayOutputStream, String str) throws IOException {
        byte[] bArr = (byte[]) this.f68557c;
        byte[] bArr2 = new byte[36];
        int length = str.length();
        while (length > 0 && t(str.charAt(length - 1))) {
            length--;
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            while (i2 < length && t(str.charAt(i2))) {
                i2++;
            }
            int i4 = i2 + 1;
            byte b = bArr[str.charAt(i2)];
            while (i4 < length && t(str.charAt(i4))) {
                i4++;
            }
            int i5 = i4 + 1;
            byte b2 = bArr[str.charAt(i4)];
            if ((b | b2) < 0) {
                kotlinx.io.a.B("invalid characters encountered in Hex string");
                return;
            }
            int i6 = i3 + 1;
            bArr2[i3] = (byte) ((b << 4) | b2);
            if (i6 == 36) {
                byteArrayOutputStream.write(bArr2);
                i3 = 0;
            } else {
                i3 = i6;
            }
            i2 = i5;
        }
        if (i3 > 0) {
            byteArrayOutputStream.write(bArr2, 0, i3);
        }
    }

    public void q(byte[] bArr, int i2, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        byte[] bArr2 = (byte[]) this.f68557c;
        byte[] bArr3 = new byte[36];
        while (i2 > 0 && t((char) bArr[i2 - 1])) {
            i2--;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            while (i3 < i2 && t((char) bArr[i3])) {
                i3++;
            }
            int i5 = i3 + 1;
            byte b = bArr2[bArr[i3]];
            while (i5 < i2 && t((char) bArr[i5])) {
                i5++;
            }
            int i6 = i5 + 1;
            byte b2 = bArr2[bArr[i5]];
            if ((b | b2) < 0) {
                kotlinx.io.a.B("invalid characters encountered in Hex data");
                return;
            }
            int i7 = i4 + 1;
            bArr3[i4] = (byte) ((b << 4) | b2);
            if (i7 == 36) {
                byteArrayOutputStream.write(bArr3);
                i4 = 0;
            } else {
                i4 = i7;
            }
            i3 = i6;
        }
        if (i4 > 0) {
            byteArrayOutputStream.write(bArr3, 0, i4);
        }
    }

    public byte[] r(int i2, String str) throws IOException {
        byte[] bArr = (byte[]) this.f68557c;
        if (str == null) {
            com.google.gson.internal.c.s("'str' cannot be null");
            return null;
        }
        if (i2 < 0 || str.length() - i2 < 0) {
            kotlinx.io.a.i("invalid offset and/or length specified");
            return null;
        }
        if ((i2 & 1) != 0) {
            kotlinx.io.a.B("a hexadecimal encoding must have an even number of characters");
            return null;
        }
        int i3 = i2 >>> 1;
        byte[] bArr2 = new byte[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = i4 + 1;
            byte b = bArr[str.charAt(i4)];
            i4 += 2;
            int i7 = bArr[str.charAt(i6)] | (b << 4);
            if (i7 < 0) {
                kotlinx.io.a.B("invalid characters encountered in Hex string");
                return null;
            }
            bArr2[i5] = (byte) i7;
        }
        return bArr2;
    }

    public m0 s() {
        t0 t0Var = (t0) this.b;
        androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) t0Var.f7707j.g(this.f68557c);
        if (f0Var != null) {
            return (m0) t0Var.f7703f.g(f0Var);
        }
        return null;
    }

    public void u() throws IOException {
        String str = (String) this.b;
        if (((FileChannel) this.f68557c) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.f68557c = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = (FileChannel) this.f68557c;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.f68557c = null;
            kotlinx.io.a.l(defpackage.w.D("Unable to lock file: '", str, "'."), th);
        }
    }

    @Override // com.swiggy.android.dw.schema.mutator.a
    public m1 v() {
        a1 a1Var = (a1) this.b;
        a1 a1Var2 = (a1) this.f68557c;
        if (a1Var2 == null) {
            return a1Var;
        }
        a1 a1Var3 = new a1(a1Var2.b, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 0, false, false, false, false, null, null, 32766);
        return a1.c(a1Var, null, n.u(a1Var.f25992c, a1Var2.f25992c, a1Var3.f25992c), (c6) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(a1Var.f25993d, a1Var2.f25993d, a1Var3.f25993d), (x5) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(a1Var.f25994e, a1Var2.f25994e, a1Var3.f25994e), ((Number) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Float.valueOf(a1Var.f25995f), Float.valueOf(a1Var2.f25995f), Float.valueOf(a1Var3.f25995f))).floatValue(), (Integer) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(a1Var.f25996g, a1Var2.f25996g, a1Var3.f25996g), (Integer) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(a1Var.f25997h, a1Var2.f25997h, null), ((com.swiggy.android.dw.schema.properties.f) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(new com.swiggy.android.dw.schema.properties.f(a1Var.f25998i), new com.swiggy.android.dw.schema.properties.f(a1Var2.f25998i), new com.swiggy.android.dw.schema.properties.f(a1Var3.f25998i))).f26159a, ((Boolean) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Boolean.valueOf(a1Var.f25999j), Boolean.valueOf(a1Var2.f25999j), Boolean.valueOf(a1Var3.f25999j))).booleanValue(), ((Boolean) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Boolean.valueOf(a1Var.f26000k), Boolean.valueOf(a1Var2.f26000k), Boolean.valueOf(a1Var3.f26000k))).booleanValue(), ((Boolean) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Boolean.valueOf(a1Var.f26001l), Boolean.valueOf(a1Var2.f26001l), Boolean.valueOf(a1Var3.f26001l))).booleanValue(), ((Boolean) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Boolean.valueOf(a1Var.f26002m), Boolean.valueOf(a1Var2.f26002m), Boolean.valueOf(a1Var3.f26002m))).booleanValue(), (Typography) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(a1Var.n, a1Var2.n, a1Var3.n), (List) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(a1Var.o, a1Var2.o, a1Var3.o), (Map) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(a1Var.p, a1Var2.p, a1Var3.p), 1);
    }

    @Override // com.google.android.exoplayer2.text.f
    public int w() {
        return ((long[]) this.f68557c).length;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031  */
    public void z(DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity, int i2) {
        String screenName;
        String clickObjectName;
        String id;
        Integer position;
        dineoutRestaurantSmallTileEntity.getClass();
        AnalyticsData analyticsData = dineoutRestaurantSmallTileEntity.getAnalyticsData();
        DineoutRestaurantSmallTileData data = dineoutRestaurantSmallTileEntity.getData();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) this.b;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "DO-Home";
        }
        String str = screenName;
        if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
            clickObjectName = "click-rx";
        } else {
            if (StringsKt.T(clickObjectName)) {
                clickObjectName = null;
            }
            if (clickObjectName == null) {
                clickObjectName = "click-rx";
            }
        }
        if (analyticsData == null || (id = analyticsData.getValue()) == null) {
            id = data.getId();
        }
        if (analyticsData != null && (position = analyticsData.getPosition()) != null) {
            i2 = position.intValue();
        }
        ((in.swiggy.android.analytics.interfaces.a) this.b).d(aVar.s(str, clickObjectName, id, i2, analyticsData != null ? analyticsData.getContext() : null, d(data, analyticsData != null ? analyticsData.getExtraData() : null)));
    }

    private final void x() {
    }

    private final void y() {
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
    }

    public /* synthetic */ b(Object obj, Object obj2, boolean z, int i2) {
        this.f68556a = i2;
        this.f68557c = obj;
        this.b = obj2;
    }

    public b(i3 i3Var) {
        this.f68556a = 9;
        this.f68557c = i3Var;
    }

    public b(Context context) {
        this.f68556a = 14;
        context.getClass();
        this.b = context;
        this.f68557c = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 16));
    }

    public b(a1 a1Var, a1 a1Var2) {
        this.f68556a = 13;
        a1Var.getClass();
        this.b = a1Var;
        this.f68557c = a1Var2;
    }

    public b(CustomIntentChooserBottomSheetFragmentV2 customIntentChooserBottomSheetFragmentV2, in.swiggy.android.web.k kVar) {
        this.f68556a = 0;
        kVar.getClass();
        this.b = customIntentChooserBottomSheetFragmentV2;
        this.f68557c = kVar;
    }

    public b(ObservableArrayList observableArrayList, Function0 function0, in.swiggy.android.pagination.d dVar, in.swiggy.android.viewutils.j jVar, SharedPreferences sharedPreferences) {
        this.f68556a = 19;
        sharedPreferences.getClass();
        this.b = observableArrayList;
        this.f68557c = function0;
    }

    public b(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar) {
        this.f68556a = 18;
        aVar.getClass();
        this.b = aVar;
        this.f68557c = bVar;
    }

    public b(ICartServiceProvider iCartServiceProvider, in.swiggy.android.listingkit.interfaces.x xVar) {
        this.f68556a = 22;
        iCartServiceProvider.getClass();
        xVar.getClass();
        this.b = iCartServiceProvider;
        this.f68557c = xVar;
    }

    public b(String str) {
        this.f68556a = 4;
        this.b = str.concat(".lck");
    }

    public b(List list) {
        this.f68556a = 7;
        this.b = list;
        this.f68557c = new v[list.size()];
    }

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f68556a = i2;
        this.b = obj;
        this.f68557c = obj2;
    }

    public b(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.widget.presearchquery.compose.factory.k kVar) {
        this.f68556a = 23;
        aVar.getClass();
        this.b = aVar;
        this.f68557c = kVar;
    }
}
