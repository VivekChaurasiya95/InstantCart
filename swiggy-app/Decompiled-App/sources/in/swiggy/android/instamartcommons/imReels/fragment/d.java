package in.swiggy.android.instamartcommons.imReels.fragment;

import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.exoplayer2.r;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamartcommons.imReels.model.ImReelsFragmentBundle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.configs.m;
import in.swiggy.android.tejas.im.configs.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.z0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55159a;
    public final /* synthetic */ ImReelsFragment b;

    public /* synthetic */ d(ImReelsFragment imReelsFragment, int i2) {
        this.f55159a = i2;
        this.b = imReelsFragment;
    }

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
        AnalyticsData analyticsDataA;
        ArrayList arrayList;
        String str;
        Object value;
        Set setJ;
        String strA;
        int i2 = this.f55159a;
        ImReelsFragment imReelsFragment = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                f fVar = ImReelsFragment.b2;
                k kVar = (k) imReelsFragment.u1();
                in.swiggy.android.instamartcommons.imReels.model.a aVar = (in.swiggy.android.instamartcommons.imReels.model.a) CollectionsKt.W(iIntValue, kVar.B);
                if (aVar != null && kVar.U3(aVar.f55177a, ImReelsViewModel$ReelAnalyticsEvent.VIDEO_START) && (analyticsDataA = aVar.f55179d.getData().a()) != null) {
                    Map<String, String> extraData = analyticsDataA.getExtraData();
                    LinkedHashMap linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : new LinkedHashMap();
                    linkedHashMap.put("bl", "IM");
                    Object obj2 = kVar.Y3().get();
                    obj2.getClass();
                    String strF = ((in.swiggy.android.instamart.repository.k) obj2).f(StoreType.PRIMARY);
                    if (strF == null) {
                        strF = "-";
                    }
                    linkedHashMap.put("storeId", strF);
                    linkedHashMap.put("vposw", String.valueOf(iIntValue));
                    ImReelsFragmentBundle imReelsFragmentBundleV3 = kVar.V3();
                    if (imReelsFragmentBundleV3 != null && (arrayList = imReelsFragmentBundleV3.f55176a) != null) {
                        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList);
                        strC.getClass();
                    }
                    in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) kVar.W3().get();
                    aVar2.a(aVar2.v(iIntValue + 1, analyticsDataA.getScreenName(), "impression-banner-video-start", analyticsDataA.getValue(), linkedHashMap));
                }
                imReelsFragment.B1().c(iIntValue);
                return Unit.f87273a;
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                f fVar2 = ImReelsFragment.b2;
                k kVar2 = (k) imReelsFragment.u1();
                in.swiggy.android.instamartcommons.imReels.model.a aVar3 = (in.swiggy.android.instamartcommons.imReels.model.a) CollectionsKt.W(iIntValue2, kVar2.B);
                if (aVar3 != null && (str = aVar3.f55177a) != null && kVar2.U3(str, ImReelsViewModel$ReelAnalyticsEvent.HALFWAY_WATCHED)) {
                    in.swiggy.android.instamart.repository.d dVar = kVar2.f55166d;
                    dVar.getClass();
                    if (!StringsKt.T(str)) {
                        q0 q0Var = dVar.f54066a;
                        do {
                            value = q0Var.getValue();
                            setJ = (Set) value;
                            if (!setJ.contains(str)) {
                                setJ = z0.j(setJ, str);
                            }
                        } while (!q0Var.j(value, setJ));
                    }
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.instamartcommons.imReels.model.h hVar = (in.swiggy.android.instamartcommons.imReels.model.h) obj;
                f fVar3 = ImReelsFragment.b2;
                hVar.getClass();
                if (hVar instanceof in.swiggy.android.instamartcommons.imReels.model.b) {
                    n nVar = ((in.swiggy.android.instamartcommons.imReels.model.b) hVar).f55181a;
                    if (nVar != null) {
                        AppCompatImageView appCompatImageView = ((in.swiggy.android.instamartcommons.databinding.d) imReelsFragment.t1()).w;
                        appCompatImageView.getClass();
                        m mVarB = nVar.b();
                        if (mVarB == null || (strA = mVarB.a()) == null || StringsKt.T(strA)) {
                            strA = null;
                        }
                        if (strA == null) {
                            appCompatImageView.setVisibility(8);
                        } else {
                            appCompatImageView.setVisibility(0);
                            int dimensionPixelSize = imReelsFragment.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_28dp);
                            int dimensionPixelSize2 = imReelsFragment.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_180dp);
                            dagger.a aVar4 = ((k) imReelsFragment.u1()).f55172j;
                            if (aVar4 == null) {
                                Intrinsics.l("dlsImageUrlBuilder");
                                throw null;
                            }
                            Object obj3 = aVar4.get();
                            obj3.getClass();
                            in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) obj3;
                            dagger.a aVar5 = ((k) imReelsFragment.u1()).f55173k;
                            if (aVar5 == null) {
                                Intrinsics.l("dlsImageLoader");
                                throw null;
                            }
                            Object obj4 = aVar5.get();
                            obj4.getClass();
                            in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj4, in.swiggy.android.instamartcommons.c.header_image_placeholder, true, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24).a(in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Instamart, Integer.valueOf(dimensionPixelSize2), Integer.valueOf(dimensionPixelSize), false, false, 994).b(dimensionPixelSize, dimensionPixelSize2, strA), appCompatImageView, imReelsFragment.a2);
                        }
                    }
                } else if (hVar instanceof in.swiggy.android.instamartcommons.imReels.model.g) {
                    in.swiggy.android.instamartcommons.imReels.adapter.c cVarC1 = imReelsFragment.C1();
                    if (!(cVarC1.o instanceof in.swiggy.android.instamartcommons.imReels.adapter.e)) {
                        cVarC1.o = in.swiggy.android.instamartcommons.imReels.adapter.e.f55135a;
                        cVarC1.f55133m.b(cVarC1.x(), null);
                    }
                } else if (hVar instanceof in.swiggy.android.instamartcommons.imReels.model.f) {
                    in.swiggy.android.instamartcommons.imReels.adapter.c cVarC2 = imReelsFragment.C1();
                    if (cVarC2.o != null) {
                        cVarC2.o = null;
                        cVarC2.f55133m.b(cVarC2.x(), null);
                    }
                } else if (hVar instanceof in.swiggy.android.instamartcommons.imReels.model.e) {
                    in.swiggy.android.instamartcommons.imReels.adapter.c cVarC3 = imReelsFragment.C1();
                    if (!(cVarC3.o instanceof in.swiggy.android.instamartcommons.imReels.adapter.d)) {
                        cVarC3.o = in.swiggy.android.instamartcommons.imReels.adapter.d.f55134a;
                        cVarC3.f55133m.b(cVarC3.x(), null);
                    }
                } else if (hVar instanceof in.swiggy.android.instamartcommons.imReels.model.d) {
                    imReelsFragment.U1 = false;
                    imReelsFragment.V1 = 0;
                    in.swiggy.android.instamartcommons.imReels.sneakpeek.b bVarB1 = imReelsFragment.B1();
                    if (!bVarB1.n) {
                        bVarB1.f55221m = false;
                        bVarB1.b();
                    }
                    Iterator it = ((in.swiggy.android.instamartcommons.imReels.player.d) imReelsFragment.A1().get()).f55196a.iterator();
                    while (it.hasNext()) {
                        ((r) it.next()).pause();
                    }
                    in.swiggy.android.instamartcommons.imReels.adapter.c cVarC4 = imReelsFragment.C1();
                    EmptyList emptyList = EmptyList.f87280a;
                    cVarC4.n = emptyList;
                    cVarC4.o = null;
                    cVarC4.f55128h = 0;
                    cVarC4.f55130j.clear();
                    cVarC4.f55129i.clear();
                    cVarC4.f55133m.b(emptyList, null);
                }
                return Unit.f87273a;
            default:
                int iIntValue3 = ((Integer) obj).intValue();
                f fVar4 = ImReelsFragment.b2;
                in.swiggy.android.instamartcommons.imReels.sneakpeek.b bVarB2 = imReelsFragment.B1();
                if (!bVarB2.n && iIntValue3 == 0) {
                    bVarB2.f55221m = true;
                    bVarB2.d();
                }
                return Unit.f87273a;
        }
    }
}
