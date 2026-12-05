package in.swiggy.android.widget.multisizemxn;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import com.swiggy.gandalf.widgets.v2.MediaType;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.v;
import in.swiggy.android.listingkit.utils.InstamartAssetExtensionReporter$AssetType;
import in.swiggy.android.listingkit.utils.g;
import in.swiggy.android.listingkit.utils.h;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.BackgroundInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.MediaConfig;
import in.swiggy.android.tejas.feature.home.model.staggeredgrid.e;
import java.util.HashMap;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.listingkit.widgets.a {
    public d0 A;
    public dagger.b B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f75865a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f75866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f75867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f75868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f75869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f75870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f75871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f75872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.p f75873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IFeatureFlags f75874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f75875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f75876m;
    public final j n;
    public final in.swiggy.android.listingkit.utils.k o;
    public final h p;
    public in.swiggy.android.listingkit.handlers.c q;
    public v r;
    public io.reactivex.d s;
    public io.reactivex.internal.disposables.a t;
    public in.swiggy.android.cappingsdk.b u;
    public MutableLiveData v;
    public MutableLiveData w;
    public in.swiggy.android.mndutils.h x;
    public n y;
    public BusinessLine z;

    public a(k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.listingkit.interfaces.k kVar2, p pVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar2, w wVar, in.swiggy.android.commonsui.utils.p pVar2, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.differentialapps.b bVar3, j jVar, in.swiggy.android.listingkit.utils.k kVar3, h hVar) {
        kVar.getClass();
        aVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        pVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        bVar2.getClass();
        iFeatureFlags.getClass();
        dVar.getClass();
        bVar3.getClass();
        jVar.getClass();
        this.f75865a = kVar;
        this.b = aVar;
        this.f75866c = cVar;
        this.f75867d = kVar2;
        this.f75868e = pVar;
        this.f75869f = bVar;
        this.f75870g = sharedPreferences;
        this.f75871h = bVar2;
        this.f75872i = wVar;
        this.f75873j = pVar2;
        this.f75874k = iFeatureFlags;
        this.f75875l = dVar;
        this.f75876m = bVar3;
        this.n = jVar;
        this.o = kVar3;
        this.p = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x012b  */
    /* JADX WARN: Code duplicated, block: B:81:0x017b  */
    @Override // in.swiggy.android.listingkit.widgets.a
    public final in.swiggy.android.listingkit.widgets.d a(int i2, String str, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine) {
        boolean z;
        boolean z2;
        RemoteLottieEntity remoteLottieEntityD;
        RemoteLottieItem data;
        MediaConfig mediaConfig;
        str.getClass();
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d)) {
            return null;
        }
        if (businessLine == BusinessLine.Instamart) {
            in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar = (in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntity;
            this.o.g(dVar, businessLine, null, null);
            ListBuilder listBuilderB = z.b();
            BackgroundInfo backGroundInfo = dVar.a().f().getBackGroundInfo();
            if (backGroundInfo != null && (mediaConfig = backGroundInfo.getMediaConfig()) != null) {
                String creativeId = mediaConfig.getCreativeId();
                MediaType mediaType = mediaConfig.getMediaType();
                listBuilderB.add(new g(creativeId, Intrinsics.e(mediaType, MediaType.MEDIA_TYPE_LOTTIE.INSTANCE) ? InstamartAssetExtensionReporter$AssetType.LOTTIE : Intrinsics.e(mediaType, MediaType.MEDIA_TYPE_VIDEO.INSTANCE) ? InstamartAssetExtensionReporter$AssetType.VIDEO : InstamartAssetExtensionReporter$AssetType.IMAGE, null, "staggered_bg_creative_id"));
                listBuilderB.add(new g(mediaConfig.getThumbnailId(), InstamartAssetExtensionReporter$AssetType.IMAGE, null, "staggered_bg_thumbnail_id"));
            }
            for (e eVar : dVar.a().e()) {
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.b bVarG = eVar.g();
                String strB = bVarG != null ? bVarG.b() : null;
                InstamartAssetExtensionReporter$AssetType instamartAssetExtensionReporter$AssetType = InstamartAssetExtensionReporter$AssetType.IMAGE;
                listBuilderB.add(new g(strB, instamartAssetExtensionReporter$AssetType, null, "overlay_icon_url"));
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.g gVarI = eVar.i();
                if (gVarI != null && (remoteLottieEntityD = gVarI.d()) != null && (data = remoteLottieEntityD.getData()) != null) {
                    listBuilderB.add(new g(data.getLottieUrl(), InstamartAssetExtensionReporter$AssetType.LOTTIE, data.getId(), "transition_lottie"));
                }
                Object objC = eVar.c();
                if (objC instanceof GridImageItem) {
                    GridImageItem gridImageItem = (GridImageItem) objC;
                    listBuilderB.add(new g(gridImageItem.getImageId(), instamartAssetExtensionReporter$AssetType, gridImageItem.getId(), "staggered_image_id"));
                } else if (objC instanceof RemoteLottieItem) {
                    RemoteLottieItem remoteLottieItem = (RemoteLottieItem) objC;
                    listBuilderB.add(new g(remoteLottieItem.getLottieUrl(), InstamartAssetExtensionReporter$AssetType.LOTTIE, remoteLottieItem.getId(), "staggered_lottie_url"));
                }
            }
            this.p.b(businessLine, dVar.a().d(), z.a(listBuilderB), null);
        }
        BusinessLine businessLine2 = this.z;
        if (businessLine2 == null) {
            Intrinsics.l("injectedBusinessLine");
            throw null;
        }
        if (businessLine2 != BusinessLine.Dineout) {
            z = false;
        } else {
            d0 d0Var = this.A;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (d0Var.i()) {
                z = true;
            } else {
                z = false;
            }
        }
        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar2 = (in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntity;
        io.reactivex.d dVar3 = this.s;
        if (dVar3 == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        io.reactivex.internal.disposables.a aVar = this.t;
        if (aVar == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        in.swiggy.android.cappingsdk.b bVar = this.u;
        if (bVar == null) {
            Intrinsics.l("frequencyCappingHelper");
            throw null;
        }
        MutableLiveData mutableLiveData = this.v;
        if (mutableLiveData == null) {
            Intrinsics.l("themeDropActivation");
            throw null;
        }
        in.swiggy.android.listingkit.handlers.c cVar = this.q;
        MutableLiveData mutableLiveData2 = this.w;
        if (mutableLiveData2 == null) {
            Intrinsics.l("widgetLevelEventLiveData");
            throw null;
        }
        in.swiggy.android.mndutils.h hVar = this.x;
        if (hVar == null) {
            Intrinsics.l("memoryStorage");
            throw null;
        }
        n nVar = this.y;
        if (nVar == null) {
            Intrinsics.l("sessionObserver");
            throw null;
        }
        v vVar = this.r;
        BusinessLine businessLine3 = this.z;
        if (businessLine3 == null) {
            Intrinsics.l("injectedBusinessLine");
            throw null;
        }
        d0 d0Var2 = this.A;
        if (d0Var2 == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        if (businessLine3 == null) {
            Intrinsics.l("injectedBusinessLine");
            throw null;
        }
        ThemeType themeTypeE = d0Var2.e(businessLine3, null, str);
        dagger.b bVar2 = this.B;
        if (bVar2 == null) {
            Intrinsics.l("dynamicCreativeViewModelMembersInjector");
            throw null;
        }
        if (z) {
            d0 d0Var3 = this.A;
            if (d0Var3 == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (d0Var3.h()) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        return new d(dVar2, str, i2, this.b, this.f75866c, this.f75865a, this.f75867d, this.f75868e, this.f75869f, this.f75870g, this.f75871h, dVar3, aVar, bVar, mutableLiveData, this.f75872i, this.f75873j, cVar, mutableLiveData2, hVar, nVar, this.f75874k, vVar, map, this.f75875l, businessLine3, themeTypeE, function0, this.f75876m, bVar2, this.n, z, z2);
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final int b() {
        return in.swiggy.android.widgets.multisizemxn.d.widget_staggered_grid;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final Class c() {
        return d.class;
    }
}
