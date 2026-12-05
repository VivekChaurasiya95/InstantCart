package in.swiggy.android.reels.viewmodel;

import android.net.Uri;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.reels.fragment.e;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mxn.feature.reels.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ReelListingEntity f62513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f62514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f62515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.reels.usecase.a f62516l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f62517m;
    public final k n;
    public final ObservableBoolean o;
    public final in.swiggy.android.reels.usecase.b p;
    public final in.swiggy.android.mxn.feature.reels.analytics.b q;
    public final c r;
    public final e s;
    public boolean t;
    public in.swiggy.android.repositories.interfaces.a u;
    public in.swiggy.android.mvvm.services.k v;
    public final LinkedHashSet w;
    public in.swiggy.android.tejas.commons.feature.reels.a x;
    public final ObservableBoolean y;
    public final ObservableInt z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ReelListingEntity reelListingEntity, int i2, boolean z, in.swiggy.android.mxn.feature.reels.usecase.a aVar, String str, k kVar, ObservableBoolean observableBoolean, in.swiggy.android.reels.usecase.b bVar, in.swiggy.android.mxn.feature.reels.analytics.b bVar2, c cVar, e eVar) {
        super(reelListingEntity);
        reelListingEntity.getClass();
        aVar.getClass();
        kVar.getClass();
        observableBoolean.getClass();
        bVar.getClass();
        bVar2.getClass();
        cVar.getClass();
        eVar.getClass();
        this.f62513i = reelListingEntity;
        this.f62514j = i2;
        this.f62515k = z;
        this.f62516l = aVar;
        this.f62517m = str;
        this.n = kVar;
        this.o = observableBoolean;
        this.p = bVar;
        this.q = bVar2;
        this.r = cVar;
        this.s = eVar;
        this.w = new LinkedHashSet();
        this.y = new ObservableBoolean(reelListingEntity.getData().r());
        this.z = new ObservableInt(0);
    }

    public static String j(String str, String str2) {
        try {
            Uri uri = Uri.parse(str);
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            queryParameterNames.getClass();
            for (String str3 : queryParameterNames) {
                if (!Intrinsics.e(str3, "source")) {
                    builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
                }
            }
            builderClearQuery.appendQueryParameter("source", str2);
            String string = builderClearQuery.build().toString();
            string.getClass();
            return string;
        } catch (Exception unused) {
            return l.p(str, StringsKt.K(str, "?", false) ? "&" : "?", "source=", str2);
        }
    }

    @Override // in.swiggy.android.mxn.feature.reels.a
    public final ReelListingEntity a() {
        return this.f62513i;
    }

    @Override // in.swiggy.android.mxn.feature.reels.a
    public final void h() {
        if (this.t || this.f59120f == null) {
            return;
        }
        this.t = true;
        ReelListingEntity reelListingEntity = this.f62513i;
        String strE = reelListingEntity.getData().e();
        String strQ = reelListingEntity.getData().q();
        String str = this.f62516l.f59134a;
        Boolean bool = this.f59120f;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        in.swiggy.android.mxn.feature.reels.analytics.b bVar = this.q;
        bVar.getClass();
        strE.getClass();
        strQ.getClass();
        str.getClass();
        boolean z = zBooleanValue;
        in.swiggy.android.analytics.interfaces.a aVar = bVar.b;
        aVar.a(aVar.s(bVar.f59124a, "reels_impression", strE, this.f62514j, "-", p0.g(new Pair("reel_id", strQ), new Pair("source", str), new Pair("render_flag", String.valueOf(z)))));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    public final Object k() {
        in.swiggy.dls.componentkit.reels.e eVar = (in.swiggy.dls.componentkit.reels.e) this.f59121g;
        if (eVar != null) {
            return eVar;
        }
        ReelListingEntity reelListingEntity = this.f62513i;
        String strO = reelListingEntity.getData().o();
        String strI = reelListingEntity.getData().i();
        String strN = reelListingEntity.getData().n();
        a aVar = new a(this);
        dagger.a aVar2 = this.f59116a;
        if (aVar2 == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        Object obj = aVar2.get();
        obj.getClass();
        in.swiggy.android.dls.imageloading.e eVar2 = new in.swiggy.android.dls.imageloading.e(strN, aVar, i.c((i) obj, in.swiggy.android.reels.b.transparent_drawable, false, null, false, 30));
        String strF = reelListingEntity.getData().f();
        dagger.a aVar3 = this.b;
        if (aVar3 == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        Object obj2 = aVar3.get();
        obj2.getClass();
        j jVar = (j) obj2;
        in.swiggy.android.mvvm.services.k kVar = this.v;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        int iN = kVar.n(g.dimen_42dp);
        in.swiggy.android.mvvm.services.k kVar2 = this.v;
        if (kVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarB = j.b(jVar, false, Integer.valueOf(kVar2.n(g.dimen_42dp)), Integer.valueOf(iN), false, false, 505);
        dagger.a aVar4 = this.f59116a;
        if (aVar4 == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        Object obj3 = aVar4.get();
        obj3.getClass();
        in.swiggy.android.dls.imageloading.e eVar3 = new in.swiggy.android.dls.imageloading.e(strF, aVarB, i.c((i) obj3, 0, false, null, false, 31));
        List listH = reelListingEntity.getData().h();
        ArrayList arrayList = new ArrayList(b0.q(listH, 10));
        Iterator it = listH.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            in.swiggy.android.tejas.commons.feature.reels.a aVar5 = (in.swiggy.android.tejas.commons.feature.reels.a) it.next();
            String strD = aVar5.d();
            String text = aVar5.a().getText();
            if (text != null) {
                str = text;
            }
            arrayList.add(new in.swiggy.dls.componentkit.reels.a(strD, str, androidx.compose.ui.unit.a.g(), new in.swiggy.android.payment.utility.placeorder.e(4, this, aVar5)));
        }
        String text2 = reelListingEntity.getData().c().getText();
        in.swiggy.dls.componentkit.reels.e eVar4 = new in.swiggy.dls.componentkit.reels.e(strO, strI, eVar2, eVar3, arrayList, text2 == null ? "" : text2, reelListingEntity.getData().l(), reelListingEntity.getData().m(), this.y, this.f59119e, this.z, this.f62515k, new BytesViewModel$asDataModel$3(0, this, b.class, "onTitleClick", "onTitleClick()V", 0), new BytesViewModel$asDataModel$4(0, this, b.class, "onLogoClick", "onLogoClick()V", 0), new BytesViewModel$asDataModel$5(0, this, b.class, "onShareClick", "onShareClick()V", 0), new BytesViewModel$asDataModel$6(0, this, b.class, "onAudioButtonClick", "onAudioButtonClick()V", 0), new BytesViewModel$asDataModel$7(1, this, b.class, "onOfferShown", "onOfferShown(I)V", 0), new BytesViewModel$asDataModel$8(1, this, b.class, "onSeek", "onSeek(I)V", 0), new BytesViewModel$asDataModel$9(0, this, b.class, "onStartSeeking", "onStartSeeking()V", 0), new BytesViewModel$asDataModel$10(0, this, b.class, "onStopSeeking", "onStopSeeking()V", 0), new BytesViewModel$asDataModel$11(0, this, b.class, "onFavouriteIconClick", "onFavouriteIconClick()V", 0), new BytesViewModel$asDataModel$12(0, this, b.class, "onVideoPlayerClicked", "onVideoPlayerClicked()V", 0));
        this.f59121g = eVar4;
        return eVar4;
    }

    public final LinkedHashSet m() {
        return this.w;
    }

    public final int n() {
        return this.f62514j;
    }

    public final in.swiggy.android.mxn.feature.reels.usecase.a o() {
        return this.f62516l;
    }
}
