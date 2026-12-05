package in.swiggy.android.track.v4.viewmodels;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.apputils.IMRatingManager$IMRatingAction;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.track.models.TrackRefreshType;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$initialiseTrackNetworkUseCase$2", f = "TrackOrderFragmentV4ViewModel.kt", l = {774, 791, 793}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackOrderFragmentV4ViewModel$initialiseTrackNetworkUseCase$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67412a;
    public Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f67414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f67415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TrackRefreshType f67416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.instrumentation.d f67417g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$initialiseTrackNetworkUseCase$2(p pVar, boolean z, TrackRefreshType trackRefreshType, in.swiggy.android.track.v4.instrumentation.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f67414d = pVar;
        this.f67415e = z;
        this.f67416f = trackRefreshType;
        this.f67417g = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackOrderFragmentV4ViewModel$initialiseTrackNetworkUseCase$2(this.f67414d, this.f67415e, this.f67416f, this.f67417g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$initialiseTrackNetworkUseCase$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:216:0x0518  */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:23:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:304:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6 A[PHI: r1 r2
  0x00a6: PHI (r1v4 ??) = (r1v2 ??), (r1v6 ??) binds: [B:28:0x0089, B:33:0x00a4] A[DONT_GENERATE, DONT_INLINE]
  0x00a6: PHI (r2v8 java.lang.Long) = (r2v6 java.lang.Long), (r2v11 java.lang.Long) binds: [B:28:0x0089, B:33:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
    
        if (r0 == r6) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009f, code lost:
    
        if (r0 == r6) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a4, code lost:
    
        if (r0 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
    
        if (r0 == r6) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v79 */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r1v84 */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference failed for: r1v86 */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX WARN: Type inference failed for: r9v52, types: [kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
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
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        in.swiggy.android.track.v4.performance.a aVar;
        in.swiggy.android.track.v4.performance.b bVar;
        Object objC;
        ?? r1;
        Long l2;
        Long lA;
        Object objC2;
        ?? r2;
        Long l3;
        Object objD;
        in.swiggy.android.tejas.feature.listing.l lVar;
        in.swiggy.android.tejas.feature.listing.l lVar2;
        Long l4;
        Object next;
        p pVar;
        String str;
        int i2;
        Iterator it;
        int i3;
        Long l5;
        String str2;
        String requestId;
        Object next2;
        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar;
        Integer num;
        String requestId2;
        Object failure;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f67413c;
        if (i4 == 0) {
            kotlin.l.b(obj);
            p pVar2 = this.f67414d;
            boolean z = !pVar2.A2;
            if (!this.f67415e || (bVar = pVar2.x2) == null) {
                aVar = null;
                r1 = z;
                if (aVar != null) {
                    l2 = aVar.b;
                } else if (r1 != 0) {
                    in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                    lA = in.swiggy.android.perfmetrics.h.a("track");
                    if (lA != null) {
                        l2 = new Long(SystemClock.uptimeMillis() - lA.longValue());
                    } else {
                        l2 = null;
                    }
                } else {
                    l2 = null;
                }
                if (aVar != null) {
                    p pVar3 = this.f67414d;
                    in.swiggy.android.track.v4.repository.j jVar = pVar3.f67599d;
                    in.swiggy.android.tejas.f fVar = aVar.f66923a;
                    String str3 = pVar3.f67600e.f66964a;
                    this.b = l2;
                    this.f67412a = r1 == true ? 1 : 0;
                    this.f67413c = 2;
                    objC2 = jVar.c(fVar, str3, this);
                    r1 = r1;
                } else {
                    l3 = l2;
                    in.swiggy.android.track.v4.repository.e eVar = this.f67414d.f67600e;
                    String str4 = eVar.f66964a;
                    TrackOrderType trackOrderType = eVar.b;
                    in.swiggy.android.track.v4.repository.f fVar2 = eVar.f66965c;
                    String str5 = eVar.f66966d;
                    str4.getClass();
                    new in.swiggy.android.track.v4.performance.f(str4, trackOrderType, fVar2.f66967a, fVar2.b, fVar2.f66968c, str5);
                    in.swiggy.android.track.v4.repository.j jVar2 = this.f67414d.f67599d;
                    this.b = l3;
                    this.f67412a = r1;
                    this.f67413c = 3;
                    objD = jVar2.d(str4, trackOrderType, fVar2, str5, this);
                }
            } else {
                TrackOrderFragmentV4ViewModel$initialiseTrackNetworkUseCase$2$initialApiLoadResult$1 trackOrderFragmentV4ViewModel$initialiseTrackNetworkUseCase$2$initialApiLoadResult$1 = new TrackOrderFragmentV4ViewModel$initialiseTrackNetworkUseCase$2$initialApiLoadResult$1(0, this.f67414d, p.class, "currentInitialLoadRequest", "currentInitialLoadRequest()Lin/swiggy/android/track/v4/performance/TrackInitialLoadRequest;", 0);
                this.f67412a = z ? 1 : 0;
                this.f67413c = 1;
                objC = bVar.c(trackOrderFragmentV4ViewModel$initialiseTrackNetworkUseCase$2$initialApiLoadResult$1, z, this);
                r2 = z;
            }
            return coroutineSingletons;
        }
        if (i4 == 1) {
            int i5 = this.f67412a;
            kotlin.l.b(obj);
            r2 = i5;
            objC = obj;
        } else if (i4 == 2) {
            int i6 = this.f67412a;
            Long l6 = this.b;
            kotlin.l.b(obj);
            l2 = l6;
            r1 = i6;
            objC2 = obj;
            lVar = (in.swiggy.android.tejas.feature.listing.l) objC2;
        } else {
            if (i4 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Long l7 = this.b;
            kotlin.l.b(obj);
            l3 = l7;
            objD = obj;
        }
        lVar = (in.swiggy.android.tejas.feature.listing.l) objD;
        l2 = l3;
        in.swiggy.android.tejas.feature.listing.l lVar3 = lVar;
        Long l8 = l2 != null ? new Long(SystemClock.uptimeMillis()) : null;
        p pVar4 = this.f67414d;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar4), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new TrackOrderFragmentV4ViewModel$initialiseTrackNetworkUseCase$2$invokeSuspend$$inlined$delayOnUiThread$default$1(pVar4, null), 2);
        this.f67414d.i2.g();
        p pVar5 = this.f67414d;
        TrackRefreshType trackRefreshType = this.f67416f;
        in.swiggy.android.track.v4.instrumentation.d dVar = this.f67417g;
        pVar5.getClass();
        lVar3.getClass();
        trackRefreshType.getClass();
        pVar5.Z.setValue(Boolean.FALSE);
        pVar5.U3();
        pVar5.g2.clear();
        if (!pVar5.T3(lVar3.i())) {
            in.swiggy.android.tejas.feature.overlay.a aVarI4 = pVar5.i4();
            in.swiggy.android.track.v4.repository.e eVar2 = pVar5.f67600e;
            String str6 = null;
            aVarI4.h(eVar2.f66964a, pVar5.f67606k, eVar2.b == TrackOrderType.INSTAMART ? OrderInfo.JOB_TYPE_INSTAMART : "REGULAR");
            ((q0) pVar5.m4()).k(EmptyList.f87280a);
            pVar5.X3().S3(null, "-");
            List listF = lVar3.f();
            String str7 = "-";
            if (listF != null) {
                pVar5.Y2();
                String strH = lVar3.h();
                if (strH == null) {
                    strH = "-";
                }
                List list = listF;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    List list2 = list;
                    if (obj2 instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.bottomstickywidget.a) {
                        arrayList.add(obj2);
                    }
                    list = list2;
                }
                List<HomeConfig> list3 = list;
                pVar5.X3().S3((in.swiggy.android.tejas.feature.home.model.pageconfig.bottomstickywidget.a) CollectionsKt.firstOrNull(arrayList), strH);
                dagger.a aVar2 = pVar5.y;
                if (aVar2 == null) {
                    Intrinsics.l("trackPageConfigProcessor");
                    throw null;
                }
                in.swiggy.android.track.viewmodels.v3.pageconfigs.a aVar3 = (in.swiggy.android.track.viewmodels.v3.pageconfigs.a) aVar2.get();
                aVar3.getClass();
                ArrayList arrayList2 = aVar3.f67857c;
                String str8 = aVar3.f67856a;
                for (HomeConfig homeConfig : list3) {
                    in.swiggy.android.tejas.feature.listing.l lVar4 = lVar3;
                    Long l9 = l2;
                    if (homeConfig instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a) {
                        ((in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a) homeConfig).i(str8);
                        arrayList2.add(homeConfig);
                    } else if (homeConfig instanceof in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) {
                        ((in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) homeConfig).m(str8);
                        arrayList2.add(homeConfig);
                    } else if (homeConfig instanceof in.swiggy.android.tejas.feature.tracking.remindNudge.model.b) {
                        ((in.swiggy.android.tejas.feature.tracking.remindNudge.model.b) homeConfig).g(str8);
                        arrayList2.add(homeConfig);
                    } else if (homeConfig instanceof in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b) {
                        ((in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b) homeConfig).m(str8);
                        arrayList2.add(homeConfig);
                    } else if (homeConfig instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.f) {
                        ((in.swiggy.android.tejas.feature.home.model.pageconfig.f) homeConfig).y(str8);
                        arrayList2.add(homeConfig);
                    }
                    lVar3 = lVar4;
                    l2 = l9;
                }
                lVar2 = lVar3;
                l4 = l2;
                dagger.a aVar4 = pVar5.y;
                if (aVar4 == null) {
                    Intrinsics.l("trackPageConfigProcessor");
                    throw null;
                }
                in.swiggy.android.track.viewmodels.v3.pageconfigs.a aVar5 = (in.swiggy.android.track.viewmodels.v3.pageconfigs.a) aVar4.get();
                aVar5.getClass();
                ArrayList arrayList3 = aVar5.f67857c;
                if (!arrayList3.isEmpty()) {
                    if (com.facebook.appevents.j.O(((IFeatureFlags) aVar5.b.get()).getValue("enable_android_track_multiple_popup_handling"), false)) {
                        try {
                            kotlin.k kVar = Result.b;
                            in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c cVar = (in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c) CollectionsKt.W(0, arrayList3);
                            in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c cVar2 = (in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c) CollectionsKt.W(1, arrayList3);
                            if (cVar != null) {
                                pVar5.w4(cVar);
                            }
                            if (cVar2 != null) {
                                pVar5.w4(cVar2);
                                failure = Unit.f87273a;
                            } else {
                                failure = null;
                            }
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        Throwable thA = Result.a(failure);
                        if (thA != null) {
                            w.l("TrackPageConfigProcesso", thA);
                        }
                    } else {
                        pVar5.w4((in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c) CollectionsKt.U(arrayList3));
                    }
                }
            } else {
                lVar2 = lVar3;
                l4 = l2;
            }
            pVar5.b2.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.track.v4.navigation.m.f66887a));
            pVar5.g2.add(new in.swiggy.android.track.viewmodels.a(in.swiggy.android.commonsui.ui.g.dimen_1dp, pVar5.f67605j));
            in.swiggy.android.track.v4.data.immersiveads.model.a aVar6 = pVar5.K2;
            Iterator it2 = lVar2.i().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!(((ListingCardEntity) next) instanceof in.swiggy.android.tejas.feature.listing.rdg.model.c));
            aVar6.f66475a = next != null;
            pVar5.K2.b = pVar5.y1.b != null;
            Iterator it3 = lVar2.i().iterator();
            int i7 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    Long l10 = l8;
                    MutableLiveData mutableLiveData = pVar5.C1;
                    Boolean bool = Boolean.FALSE;
                    if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                        if (mutableLiveData != null) {
                            mutableLiveData.setValue(bool);
                        }
                    } else if (mutableLiveData != null) {
                        mutableLiveData.postValue(bool);
                    }
                    MutableLiveData mutableLiveData2 = pVar5.h2;
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                        if (mutableLiveData2 != null) {
                            mutableLiveData2.setValue(bool2);
                        }
                    } else if (mutableLiveData2 != null) {
                        mutableLiveData2.postValue(bool2);
                    }
                    pVar5.j2.f(true);
                    pVar5.S4(true);
                    Bundle bundle = pVar5.f57508a;
                    if (bundle == null || !bundle.getBoolean("showAskRating")) {
                        pVar = pVar5;
                    } else {
                        in.swiggy.android.commons.utils.a aVar7 = pVar5.R;
                        if (aVar7 == null) {
                            Intrinsics.l("appBuildDetails");
                            throw null;
                        }
                        if (((in.swiggy.android.dependencyconfig.d) aVar7).a() != AppType.Instamart) {
                            pVar = pVar5;
                            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new TrackOrderFragmentV4ViewModel$showAskInAppRating$$inlined$delayOnUiThread$1(((Number) pVar.N2.getF87262a()).longValue(), null, pVar), 2);
                        } else if (com.facebook.appevents.j.O(pVar5.f67602g.getValue("android_im_rating_config_kill_switch"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) || com.google.android.play.core.splitinstall.l.f22821a) {
                            pVar = pVar5;
                        } else {
                            Object obj3 = pVar5.d4().get();
                            obj3.getClass();
                            SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                            String string = StringsKt.u0(pVar5.f67600e.f66964a).toString();
                            String string2 = sharedPreferences.getString("im_last_rated_order_id", "");
                            str = string2 != null ? string2 : "";
                            if (com.google.android.play.core.appupdate.b.v0(string) && Intrinsics.e(string, str)) {
                                pVar = pVar5;
                            } else {
                                int i8 = sharedPreferences.getInt("im_completed_order_count", 0) + 1;
                                sharedPreferences.edit().putInt("im_completed_order_count", i8).putString("im_last_rated_order_id", string).commit();
                                int i9 = ((in.swiggy.android.apputils.k) pVar5.O2.getF87262a()).b;
                                if (i9 <= 0 || !(i8 == 1 || i8 % i9 == 0)) {
                                    pVar = pVar5;
                                } else {
                                    IMRatingManager$IMRatingAction iMRatingManager$IMRatingActionY = com.google.android.play.core.splitinstall.l.Y(sharedPreferences);
                                    if (iMRatingManager$IMRatingActionY != IMRatingManager$IMRatingAction.SUPPRESS) {
                                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                        editorEdit.putString("im_pending_rating_action", iMRatingManager$IMRatingActionY.name());
                                        editorEdit.commit();
                                        i2 = 1;
                                        com.google.android.play.core.splitinstall.l.f22821a = true;
                                    } else {
                                        i2 = 1;
                                    }
                                    int i10 = n.f67574a[iMRatingManager$IMRatingActionY.ordinal()];
                                    if (i10 == i2) {
                                        pVar = pVar5;
                                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new TrackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$1(((in.swiggy.android.apputils.k) pVar.O2.getF87262a()).f30339a, null, pVar, sharedPreferences, iMRatingManager$IMRatingActionY), 2);
                                    } else if (i10 != 2) {
                                        if (i10 != 3) {
                                            androidx.work.impl.model.p.j();
                                            return null;
                                        }
                                        pVar = pVar5;
                                    } else {
                                        long j2 = ((in.swiggy.android.apputils.k) pVar5.O2.getF87262a()).f30339a;
                                        d0 viewModelScope = ViewModelKt.getViewModelScope(pVar5);
                                        CoroutineContext coroutineContextQ = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                                        TrackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$2 trackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$2 = new TrackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$2(j2, null, pVar5, sharedPreferences, iMRatingManager$IMRatingActionY);
                                        pVar = pVar5;
                                        kotlinx.coroutines.n.w(viewModelScope, coroutineContextQ, null, trackOrderFragmentV4ViewModel$showIMInAppRating$$inlined$delayOnUiThread$2, 2);
                                    }
                                }
                            }
                        }
                    }
                    Long lValueOf = l10 != null ? Long.valueOf(SystemClock.uptimeMillis() - l10.longValue()) : null;
                    in.swiggy.android.perfmetrics.b bVar3 = in.swiggy.android.perfmetrics.h.f62120a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    in.swiggy.android.track.v4.performance.c cVarA = ((in.swiggy.android.track.v4.performance.d) pVar.s.get()).a();
                    cVarA.getClass();
                    linkedHashMap.putAll(cVarA.f66927a ? o0.b(new Pair("track_initial_load_optimisation_enabled", bool2)) : p0.c());
                    if (l4 != null) {
                        linkedHashMap.put("track_page_load_prefetch_ms", Long.valueOf(l4.longValue()));
                    }
                    if (lValueOf != null) {
                        linkedHashMap.put("track_parse_response_ms", Long.valueOf(lValueOf.longValue()));
                    }
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(2, "track", linkedHashMap));
                    pVar.A2 = true;
                    if (dVar == null) {
                        break;
                    }
                    androidx.compose.ui.platform.b bVar4 = Intrinsics.e(dVar.f66845a, pVar.f67600e.f66964a) ? in.swiggy.android.track.v4.instrumentation.c.f66844c : new in.swiggy.android.track.v4.instrumentation.b();
                    in.swiggy.android.dls.titleBar.delegate.f fVar3 = pVar.s2;
                    if (fVar3 != null) {
                        fVar3.v(dVar, bVar4);
                        break;
                    }
                    Intrinsics.l("m2Instrumentation");
                    throw null;
                }
                ListingCardEntity listingCardEntity = (ListingCardEntity) it3.next();
                in.swiggy.android.track.mxncards.factories.a aVar8 = (in.swiggy.android.track.mxncards.factories.a) pVar5.n4().get();
                RequestContextMetadata contextMetadata = listingCardEntity.getContextMetadata();
                aVar8.M = contextMetadata != null ? contextMetadata.getRequestId() : str6;
                ListingCardEntity listingCardEntityW3 = pVar5.W3(listingCardEntity);
                if (listingCardEntityW3 instanceof in.swiggy.android.track.v4.data.mapwidget.model.d) {
                    in.swiggy.android.track.v4.data.mapwidget.model.d dVar2 = (in.swiggy.android.track.v4.data.mapwidget.model.d) listingCardEntityW3;
                    it = it3;
                    String str9 = dVar2.f66500a.u;
                    if (!com.google.android.play.core.appupdate.b.v0(str9)) {
                        str9 = str6;
                    }
                    pVar5.H2 = str9;
                    in.swiggy.android.track.v4.data.mapwidget.model.c cVar3 = dVar2.f66500a;
                    i3 = i7;
                    pVar5.E2 = cVar3.f66488a;
                    pVar5.F2 = cVar3.q;
                    RequestContextMetadata contextMetadata2 = listingCardEntity.getContextMetadata();
                    if (contextMetadata2 == null || (requestId2 = contextMetadata2.getRequestId()) == null) {
                        requestId2 = str7;
                    }
                    pVar5.D2 = requestId2;
                    pVar5.G2 = Boolean.valueOf(dVar2.f66500a.f66493g);
                    if (dVar2.f66500a.r != TrackDisplayState.TRACK_DISPLAY_STATE_IMMERSIVE_ADS && !pVar5.K2.b) {
                        pVar5.u4();
                    }
                    in.swiggy.android.track.v4.data.mapwidget.model.c cVar4 = dVar2.f66500a;
                    pVar5.Q4(cVar4.n.intValue(), true, cVar4.r == TrackDisplayState.TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH);
                    l5 = l8;
                    str2 = str7;
                    ?? r9 = str6;
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar5), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), r9, new TrackOrderFragmentV4ViewModel$handleWidgetLoad$$inlined$delayOnUiThread$default$1(r9, pVar5, pVar5.f67600e.f66964a, dVar2), 2);
                } else {
                    it = it3;
                    i3 = i7;
                    l5 = l8;
                    str2 = str7;
                    if (listingCardEntityW3 instanceof in.swiggy.android.track.v4.data.toolbarwidget.model.e) {
                        RequestContextMetadata contextMetadata3 = listingCardEntity.getContextMetadata();
                        if (contextMetadata3 == null || (requestId = contextMetadata3.getRequestId()) == null) {
                            requestId = str2;
                        }
                        pVar5.J2 = requestId;
                        in.swiggy.android.track.v4.data.toolbarwidget.model.e eVar3 = (in.swiggy.android.track.v4.data.toolbarwidget.model.e) listingCardEntityW3;
                        pVar5.A4(eVar3.f66692a, requestId);
                        pVar5.V4(pVar5.Z3(eVar3.f66692a));
                    }
                }
                if (listingCardEntityW3 != null) {
                    int i11 = i3 + 1;
                    in.swiggy.android.mvvm.base.a aVarO4 = pVar5.o4(i11, listingCardEntityW3);
                    if (aVarO4 != null) {
                        in.swiggy.android.viewmodelfactoryutils.b bVar5 = pVar5.z;
                        if (bVar5 == null) {
                            Intrinsics.l("entityInstrumentor");
                            throw null;
                        }
                        bVar5.a(listingCardEntityW3, aVarO4, pVar5.f67606k);
                        if (aVarO4 instanceof in.swiggy.android.track.v4.viewmodels.widgetvm.d0) {
                            in.swiggy.android.track.v4.viewmodels.widgetvm.d0 d0Var = (in.swiggy.android.track.v4.viewmodels.widgetvm.d0) aVarO4;
                            d0Var.I = pVar5.t;
                            in.swiggy.android.track.v4.data.immersiveads.model.a aVar9 = pVar5.K2;
                            d0Var.u.f(aVar9.f66480g);
                            d0Var.v.f(aVar9.c());
                            if (!pVar5.D4()) {
                                d0Var.R3(true, false);
                            }
                            d0Var.q = new l(pVar5, 5);
                            d0Var.r = new m(pVar5, 2);
                        }
                        if (aVarO4 instanceof in.swiggy.android.track.v4.viewmodels.immersiveads.h) {
                            in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar2 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) aVarO4;
                            in.swiggy.android.track.v4.data.immersiveads.model.a aVar10 = pVar5.K2;
                            ObservableField observableField = pVar5.y1;
                            if (Intrinsics.e(pVar5.G2, Boolean.FALSE)) {
                                i3 = i11;
                            } else {
                                aVar10.f66480g = hVar2.y.b;
                                aVar10.f66481h = ((Boolean) pVar5.S2.getF87262a()).booleanValue();
                                Iterator it4 = pVar5.g2.iterator();
                                do {
                                    if (!it4.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it4.next();
                                } while (!(((in.swiggy.android.mvvm.base.a) next2) instanceof in.swiggy.android.track.v4.viewmodels.widgetvm.d0));
                                in.swiggy.android.mvvm.base.a aVar11 = (in.swiggy.android.mvvm.base.a) next2;
                                in.swiggy.android.track.v4.viewmodels.widgetvm.d0 d0Var2 = aVar11 instanceof in.swiggy.android.track.v4.viewmodels.widgetvm.d0 ? (in.swiggy.android.track.v4.viewmodels.widgetvm.d0) aVar11 : null;
                                if (d0Var2 != null) {
                                    d0Var2.u.f(aVar10.f66480g);
                                    d0Var2.v.f(aVar10.c());
                                }
                                pVar5.q4();
                                Object obj4 = observableField.b;
                                if (obj4 != null) {
                                    if (trackRefreshType == TrackRefreshType.SILENT_REFRESH || trackRefreshType == TrackRefreshType.SILENT_REFRESH_WITH_LOADER) {
                                        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar3 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) obj4;
                                        if (hVar3 != null) {
                                            hVar3.onRelease();
                                        }
                                        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar4 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField.b;
                                        if (hVar4 != null) {
                                            int i12 = hVar4.K;
                                            hVar2.K = i12;
                                            Iterator it5 = hVar2.z.iterator();
                                            while (it5.hasNext()) {
                                                ((in.swiggy.android.track.v4.viewmodels.immersiveads.e) it5.next()).j(i12);
                                            }
                                            hVar2.j(hVar4.L);
                                        }
                                    } else if (((Boolean) pVar5.y2.getF87262a()).booleanValue()) {
                                        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar5 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField.b;
                                        if (hVar5 != null) {
                                            hVar5.onRelease();
                                        }
                                    } else {
                                        i3 = i11;
                                    }
                                }
                                hVar2.g(ViewModelKt.getViewModelScope(pVar5));
                                in.swiggy.android.track.v4.viewmodels.immersiveads.i iVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.i) pVar5.A1.getF87262a();
                                iVar.getClass();
                                hVar2.M = iVar;
                                MutableLiveData mutableLiveData3 = pVar5.A0;
                                mutableLiveData3.getClass();
                                hVar2.N = mutableLiveData3;
                                hVar2.f();
                                ObservableArrayList observableArrayList = hVar2.z;
                                ObservableField observableField2 = hVar2.H;
                                Integer num2 = (Integer) observableField2.b;
                                in.swiggy.android.track.v4.viewmodels.immersiveads.e eVar4 = (in.swiggy.android.track.v4.viewmodels.immersiveads.e) CollectionsKt.W(num2 != null ? num2.intValue() : -1, observableArrayList);
                                String str10 = hVar2.b().f66964a;
                                i3 = i11;
                                String strB = eVar4 != null ? eVar4.b() : null;
                                str = strB != null ? strB : "";
                                String strValueOf = String.valueOf(observableField2.b);
                                Boolean bool3 = (Boolean) mutableLiveData3.getValue();
                                hVar2.i(str10, new in.swiggy.android.track.v4.repository.f(str, strValueOf, ((bool3 == null || bool3.booleanValue()) ? TrackDisplayState.TRACK_DISPLAY_STATE_MAPS : TrackDisplayState.TRACK_DISPLAY_STATE_IMMERSIVE_ADS).toString(), 8));
                                hVar2.O = new l(pVar5, 6);
                                observableField.f(hVar2);
                                if ((trackRefreshType == TrackRefreshType.SILENT_REFRESH || trackRefreshType == TrackRefreshType.SILENT_REFRESH_WITH_LOADER) && (hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField.b) != null && (num = (Integer) hVar.H.b) != null) {
                                    hVar.W.invoke(Integer.valueOf(num.intValue()));
                                }
                                u1 u1Var = pVar5.B2;
                                if (u1Var != null) {
                                    u1Var.e(null);
                                }
                                pVar5.B2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar5), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new TrackOrderFragmentV4ViewModel$handleImmersiveAdsViewModel$$inlined$delayOnUiThread$default$1(pVar5, null), 2);
                            }
                        } else {
                            i3 = i11;
                            pVar5.g2.add(aVarO4);
                        }
                    } else {
                        i3 = i11;
                    }
                }
                it3 = it;
                i7 = i3;
                str7 = str2;
                l8 = l5;
                str6 = null;
            }
        } else {
            if (dVar != null) {
                in.swiggy.android.dls.titleBar.delegate.f fVar4 = pVar5.s2;
                if (fVar4 == null) {
                    Intrinsics.l("m2Instrumentation");
                    throw null;
                }
                fVar4.v(dVar, new in.swiggy.android.track.v4.instrumentation.a("refresh_failed", "Layout API returned error"));
            }
            Long lValueOf2 = l8 != null ? Long.valueOf(SystemClock.uptimeMillis() - l8.longValue()) : null;
            in.swiggy.android.perfmetrics.b bVar6 = in.swiggy.android.perfmetrics.h.f62120a;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            in.swiggy.android.track.v4.performance.c cVarA2 = ((in.swiggy.android.track.v4.performance.d) pVar5.s.get()).a();
            cVarA2.getClass();
            linkedHashMap2.putAll(cVarA2.f66927a ? o0.b(new Pair("track_initial_load_optimisation_enabled", Boolean.TRUE)) : p0.c());
            if (l2 != null) {
                linkedHashMap2.put("track_page_load_prefetch_ms", Long.valueOf(l2.longValue()));
            }
            if (lValueOf2 != null) {
                linkedHashMap2.put("track_parse_response_ms", Long.valueOf(lValueOf2.longValue()));
            }
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(2, "track", linkedHashMap2));
            pVar5.A2 = true;
        }
        return Unit.f87273a;
        aVar = (in.swiggy.android.track.v4.performance.a) objC;
        r1 = r2;
        if (aVar != null) {
            l2 = aVar.b;
        } else if (r1 != 0) {
            in.swiggy.android.perfmetrics.b bVar7 = in.swiggy.android.perfmetrics.h.f62120a;
            lA = in.swiggy.android.perfmetrics.h.a("track");
            if (lA != null) {
                l2 = new Long(SystemClock.uptimeMillis() - lA.longValue());
            } else {
                l2 = null;
            }
        } else {
            l2 = null;
        }
        if (aVar != null) {
            p pVar6 = this.f67414d;
            in.swiggy.android.track.v4.repository.j jVar3 = pVar6.f67599d;
            in.swiggy.android.tejas.f fVar5 = aVar.f66923a;
            String str11 = pVar6.f67600e.f66964a;
            this.b = l2;
            this.f67412a = r1 == true ? 1 : 0;
            this.f67413c = 2;
            objC2 = jVar3.c(fVar5, str11, this);
            r1 = r1;
        } else {
            l3 = l2;
            in.swiggy.android.track.v4.repository.e eVar5 = this.f67414d.f67600e;
            String str12 = eVar5.f66964a;
            TrackOrderType trackOrderType2 = eVar5.b;
            in.swiggy.android.track.v4.repository.f fVar6 = eVar5.f66965c;
            String str13 = eVar5.f66966d;
            str12.getClass();
            new in.swiggy.android.track.v4.performance.f(str12, trackOrderType2, fVar6.f66967a, fVar6.b, fVar6.f66968c, str13);
            in.swiggy.android.track.v4.repository.j jVar4 = this.f67414d.f67599d;
            this.b = l3;
            this.f67412a = r1;
            this.f67413c = 3;
            objD = jVar4.d(str12, trackOrderType2, fVar6, str13, this);
        }
        return coroutineSingletons;
    }
}
