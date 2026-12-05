package in.swiggy.android.feature.featureFlags.v2.constants;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.apputils.x;
import in.swiggy.android.commonsui.model.AsyncLayoutType;
import in.swiggy.android.discovery.viewmodels.w;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.mxn.l;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.utils.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executors;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.n;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48728a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f48728a) {
            case 0:
                e eVar = e.f48729a;
                HashMap mapC = x.c();
                ConfigSource configSource = ConfigSource.LAUNCH;
                ArrayList arrayListE = e.e(mapC, configSource);
                ArrayList arrayListD = e.d(in.swiggy.android.feature.featureFlags.b.f48705a, configSource);
                ArrayList arrayListE2 = e.e(x.d(), configSource);
                com.moengage.core.internal.utils.f fVar = in.swiggy.android.feature.featureFlags.d.f48706a;
                List listC = e.c(CollectionsKt.j0(e.d(fVar, configSource), CollectionsKt.j0(arrayListE2, CollectionsKt.j0(arrayListD, arrayListE))));
                HashMap mapD = x.d();
                ConfigSource configSource2 = ConfigSource.PRE_LAUNCH;
                ArrayList arrayListJ0 = CollectionsKt.j0(e.c(CollectionsKt.j0(e.d(fVar, configSource2), e.e(mapD, configSource2))), listC);
                LinkedHashMap linkedHashMapG = k.g();
                ConfigSource configSource3 = ConfigSource.SETTINGS;
                ArrayList arrayListE3 = e.e(linkedHashMapG, configSource3);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("im_home_hide_bottombar_onscroll", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                return CollectionsKt.j0(e.c(CollectionsKt.j0(e.e(linkedHashMap, configSource3), arrayListE3)), arrayListJ0);
            case 1:
                return 0;
            case 2:
                return Integer.valueOf(com.bumptech.glide.d.Q());
            case 3:
                return x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData());
            case 4:
                return Unit.f87273a;
            case 5:
                return new r0(z1.f88597a, in.swiggy.android.mediabucketizer.model.d.f55630a);
            case 6:
                return Integer.valueOf(in.swiggy.android.dls.g.slateAlpha45);
            case 7:
                return Integer.valueOf(in.swiggy.android.dls.g.slateAlpha15);
            case 8:
                return Integer.valueOf(in.swiggy.android.dls.g.violet4);
            case 9:
                return Integer.valueOf(in.swiggy.android.dls.g.violet4);
            case 10:
                return n.a(kotlin.coroutines.g.c(n.d(), in.swiggy.android.commons.utils.f.b().R0()));
            case 11:
                return new HashMap();
            case 12:
                return new HashMap();
            case 13:
                return new HashMap();
            case 14:
                return new HashMap();
            case 15:
                return new HashMap();
            case 16:
                return new HashMap();
            case 17:
                return new HashMap();
            case 18:
                return new HashMap();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new HashMap();
            case 20:
                return new HashMap();
            case 21:
                return Integer.valueOf(in.swiggy.android.food.e.food_container_layout_v3);
            case 22:
                return p0.e(new Pair(AsyncLayoutType.LAUNCH, p0.e(new Pair(Integer.valueOf(in.swiggy.android.itemcollection.c.item_collection_quicks_dish_item), new in.swiggy.android.commonsui.model.a(0, 10)), new Pair(Integer.valueOf(l.item_collection_quicks), new in.swiggy.android.commonsui.model.a(0, 4)))));
            case 23:
                return new w();
            case 24:
                return new in.swiggy.android.discovery.navigation.b();
            case 25:
                return Unit.f87273a;
            case 26:
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new LinkedHashSet();
            case 28:
                return new in.swiggy.android.mxn_common.bindingadapters.a();
            default:
                return Executors.newSingleThreadExecutor();
        }
    }

    public /* synthetic */ d(int i2) {
        this.f48728a = i2;
    }
}
