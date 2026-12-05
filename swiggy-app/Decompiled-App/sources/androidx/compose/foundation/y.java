package androidx.compose.foundation;

import android.content.SharedPreferences;
import androidx.compose.runtime.w2;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.kmm.asseturlbuilder.assettransformers.AssetProvider;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventTable;
import in.swiggy.swiggylytics.core.store.CommonEventsDao_Impl;
import in.swiggy.swiggylytics.core.store.EventDao_AppDatabase_Impl;
import in.swiggy.swiggylytics.core.store.EventTable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5328a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5329c;

    public /* synthetic */ y(int i2, Object obj, Object obj2) {
        this.f5328a = i2;
        this.b = obj;
        this.f5329c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String value;
        int i2 = this.f5328a;
        int i3 = 2;
        boolean z = false;
        z = false;
        int i4 = 1;
        Object obj2 = this.f5329c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                h0Var.a();
                androidx.compose.ui.graphics.drawscope.d.i0(h0Var, (androidx.compose.ui.graphics.l) obj3, (androidx.compose.ui.graphics.w) obj2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                return Unit.f87273a;
            case 1:
                androidx.compose.foundation.layout.v1 v1Var = (androidx.compose.foundation.layout.v1) obj3;
                androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) obj2;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                boolean z2 = v1Var.q;
                float f2 = v1Var.o;
                if (z2) {
                    androidx.compose.ui.layout.s1.k(s1Var, t1Var, s1Var.S(f2), s1Var.S(v1Var.p));
                } else {
                    s1Var.f(t1Var, s1Var.S(f2), s1Var.S(v1Var.p), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                return Unit.f87273a;
            case 2:
                androidx.compose.foundation.layout.z1 z1Var = (androidx.compose.foundation.layout.z1) obj3;
                androidx.compose.ui.layout.t1 t1Var2 = (androidx.compose.ui.layout.t1) obj2;
                androidx.compose.ui.layout.s1 s1Var2 = (androidx.compose.ui.layout.s1) obj;
                boolean z3 = z1Var.s;
                float f3 = z1Var.o;
                if (z3) {
                    androidx.compose.ui.layout.s1.k(s1Var2, t1Var2, s1Var2.S(f3), s1Var2.S(z1Var.p));
                } else {
                    s1Var2.f(t1Var2, s1Var2.S(f3), s1Var2.S(z1Var.p), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                return Unit.f87273a;
            case 3:
                Function1 function1 = (Function1) obj2;
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) obj;
                if (!Intrinsics.e((androidx.compose.ui.text.input.y) obj3, yVar)) {
                    function1.invoke(yVar);
                }
                return Unit.f87273a;
            case 4:
                androidx.compose.foundation.text.i1 i1Var = (androidx.compose.foundation.text.i1) obj3;
                androidx.compose.ui.graphics.w wVar = (androidx.compose.ui.graphics.w) obj2;
                androidx.compose.ui.node.h0 h0Var2 = (androidx.compose.ui.node.h0) obj;
                h0Var2.a();
                if (((Boolean) ((w2) i1Var.s).getValue()).booleanValue() || ((Boolean) ((w2) i1Var.t).getValue()).booleanValue()) {
                    androidx.compose.ui.graphics.drawscope.d.A(h0Var2, wVar, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 126);
                }
                return Unit.f87273a;
            case 5:
                return new androidx.compose.foundation.text.c2(z ? 1 : 0, (androidx.compose.runtime.h1) obj3, (androidx.compose.foundation.interaction.l) obj2);
            case 6:
                androidx.collection.q0 q0Var = (androidx.collection.q0) obj2;
                ((androidx.compose.runtime.s) obj3).A(obj);
                if (q0Var != null) {
                    q0Var.a(obj);
                }
                return Unit.f87273a;
            case 7:
                ObservableField observableField = (ObservableField) obj3;
                ((androidx.compose.runtime.d0) obj).getClass();
                in.swiggy.android.composer.common.n nVar = new in.swiggy.android.composer.common.n(z ? 1 : 0, (androidx.compose.runtime.h1) obj2);
                observableField.z(nVar);
                return new androidx.compose.foundation.text.c2(i4, observableField, nVar);
            case 8:
                ObservableBoolean observableBoolean = (ObservableBoolean) obj3;
                ((androidx.compose.runtime.d0) obj).getClass();
                in.swiggy.android.composer.common.n nVar2 = new in.swiggy.android.composer.common.n(i4, (androidx.compose.runtime.h1) obj2);
                observableBoolean.z(nVar2);
                return new androidx.compose.foundation.text.c2(i3, observableBoolean, nVar2);
            case 9:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                dagger.a aVar = (dagger.a) obj2;
                BusinessLine businessLine = (BusinessLine) obj;
                businessLine.getClass();
                String string = sharedPreferences.getString("use_eco_image_video_quality", "true");
                if (string == null) {
                    string = "";
                }
                com.facebook.appevents.j.O(string, false);
                int i5 = in.swiggy.android.dagger.f.f39570a[businessLine.ordinal()];
                if (i5 == 1 || i5 == 2) {
                    value = ((IFeatureFlags) aVar.get()).getValue("dineout_base_url_wp");
                    if (value == null) {
                        value = "dineout-media-assets.swiggy.com";
                    }
                } else if (i5 != 3) {
                    value = in.swiggy.android.apputils.r.b(sharedPreferences);
                } else {
                    value = ((IFeatureFlags) aVar.get()).getValue("instamart_base_url_wp");
                    if (value == null) {
                        value = "instamart-media-assets.swiggy.com";
                    }
                }
                return com.payu.crashlogger.e.E(AssetProvider.CLOUDINARY, value, kotlin.collections.a0.j("swiggy", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "upload"), kotlin.collections.a0.j("swiggy", CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO, "upload"), kotlin.collections.a0.j("swiggy", "raw", "upload"));
            case 10:
                in.swiggy.android.mvvm.home.viewmodel.w wVar2 = (in.swiggy.android.mvvm.home.viewmodel.w) obj2;
                ((CartType) obj).getClass();
                if (((ICartService) obj3).getCart() != null && !wVar2.l5) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 11:
                in.swiggy.android.perfkit.utils.b bVar = (in.swiggy.android.perfkit.utils.b) obj3;
                in.swiggy.android.perfkit.d dVar = (in.swiggy.android.perfkit.d) obj;
                dVar.getClass();
                bVar.getClass();
                bVar.b(PerfkitLogLevel.DEBUG, "AppLaunchCallback: " + dVar);
                ((in.swiggy.android.perfkit.perfkit.e) obj2).a(dVar);
                return Unit.f87273a;
            case 12:
                return MroCartService.observeFoodCartEvents$lambda$0((ICartService) obj3, (MroCartService) obj2, (Boolean) obj);
            case 13:
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                ((CommonEventsDao_Impl) obj3).f85656c.X(aVar2, (CommonEventTable[]) obj2);
                return Unit.f87273a;
            case 14:
                androidx.sqlite.a aVar3 = (androidx.sqlite.a) obj;
                aVar3.getClass();
                ((EventDao_AppDatabase_Impl) obj3).f85658c.X(aVar3, (EventTable[]) obj2);
                return Unit.f87273a;
            default:
                ((kotlinx.coroutines.android.d) obj3).f87712a.removeCallbacks((androidx.activity.d) obj2);
                return Unit.f87273a;
        }
    }
}
