package in.swiggy.android.menupage.viewmodel;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.gson.JsonElement;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$fetchMenuListing$3", f = "MenuFragmentViewModel.kt", l = {1156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFragmentViewModel$fetchMenuListing$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56826a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PostableMenuRequest f56827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f56828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f56829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f56830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f56831g;

    /* JADX INFO: renamed from: in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$fetchMenuListing$3$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$fetchMenuListing$3$1", f = "MenuFragmentViewModel.kt", l = {1263, 1294, 1303, 1316, 1326}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f56832a;
        public LinkedHashMap b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f56833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public in.swiggy.android.menucommons.instrumentation.a f56834d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f56835e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Object f56836f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public in.swiggy.android.tejas.f f56837g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double f56838h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public double f56839i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f56840j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f56841k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f56842l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final /* synthetic */ s f56843m;
        public final /* synthetic */ PostableMenuRequest n;
        public final /* synthetic */ boolean o;
        public final /* synthetic */ boolean p;
        public final /* synthetic */ String q;
        public final /* synthetic */ String r;

        /* JADX INFO: renamed from: in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$fetchMenuListing$3$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$fetchMenuListing$3$1$2", f = "MenuFragmentViewModel.kt", l = {1327}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56844a;
            public final /* synthetic */ s b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ in.swiggy.android.tejas.f f56845c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f56846d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(s sVar, in.swiggy.android.tejas.f fVar, boolean z, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = sVar;
                this.f56845c = fVar;
                this.f56846d = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass2(this.b, this.f56845c, this.f56846d, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f56844a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    this.f56844a = 1;
                    if (this.b.v5(this.f56845c, this.f56846d, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(s sVar, PostableMenuRequest postableMenuRequest, boolean z, boolean z2, String str, String str2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f56843m = sVar;
            this.n = postableMenuRequest;
            this.o = z;
            this.p = z2;
            this.q = str;
            this.r = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f56843m, this.n, this.o, this.p, this.q, this.r, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:167:0x0452  */
        /* JADX WARN: Code duplicated, block: B:169:0x045a  */
        /* JADX WARN: Code duplicated, block: B:171:0x0460  */
        /* JADX WARN: Code duplicated, block: B:173:0x047c  */
        /* JADX WARN: Code duplicated, block: B:175:0x0488  */
        /* JADX WARN: Code duplicated, block: B:181:0x04bd  */
        /* JADX WARN: Code duplicated, block: B:182:0x04c3  */
        /* JADX WARN: Code duplicated, block: B:184:0x04d8  */
        /* JADX WARN: Code duplicated, block: B:186:0x04e6  */
        /* JADX WARN: Code duplicated, block: B:188:0x04ea  */
        /* JADX WARN: Code duplicated, block: B:190:0x050c  */
        /* JADX WARN: Code duplicated, block: B:192:0x052e  */
        /* JADX WARN: Code duplicated, block: B:194:0x0536  */
        /* JADX WARN: Code duplicated, block: B:196:0x0548  */
        /* JADX WARN: Code duplicated, block: B:213:0x05c6  */
        /* JADX WARN: Code duplicated, block: B:216:0x0601  */
        /* JADX WARN: Code duplicated, block: B:218:0x0614  */
        /* JADX WARN: Code duplicated, block: B:220:0x061a  */
        /* JADX WARN: Code duplicated, block: B:222:0x0637  */
        /* JADX WARN: Code duplicated, block: B:224:0x0658  */
        /* JADX WARN: Code duplicated, block: B:226:0x065e  */
        /* JADX WARN: Code duplicated, block: B:228:0x0667 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:234:0x0676 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:235:0x0678  */
        /* JADX WARN: Code duplicated, block: B:236:0x067d  */
        /* JADX WARN: Code duplicated, block: B:239:0x06ca  */
        /* JADX WARN: Code duplicated, block: B:243:0x06e2  */
        /* JADX WARN: Code duplicated, block: B:246:0x06e7  */
        /* JADX WARN: Code duplicated, block: B:248:0x06ed  */
        /* JADX WARN: Code duplicated, block: B:250:0x06f4  */
        /* JADX WARN: Code duplicated, block: B:258:0x049e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:265:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:267:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:268:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:30:0x013d  */
        /* JADX WARN: Code duplicated, block: B:74:0x01cf  */
        /* JADX WARN: Instruction removed from duplicated block: B:171:0x0460, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:175:0x0488, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:190:0x050c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:222:0x0637, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v12, types: [in.swiggy.android.tejas.f, java.lang.String, java.util.LinkedHashMap] */
        /* JADX WARN: Type inference failed for: r16v11, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r7v22, types: [in.swiggy.android.tejas.f, java.lang.String, java.util.LinkedHashMap] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons;
            double d2;
            Map mapC;
            double d3;
            String str;
            in.swiggy.android.menucommons.instrumentation.a aVar;
            boolean z;
            String str2;
            String str3;
            s sVar;
            LinkedHashMap linkedHashMap;
            in.swiggy.android.tejas.h hVarB;
            String str4;
            int i2;
            in.swiggy.android.menucommons.instrumentation.a aVar2;
            double d4;
            Response response;
            double d5;
            String str5;
            long j2;
            long j3;
            String str6;
            int i3;
            double d6;
            double d7;
            Object objA;
            CoroutineSingletons coroutineSingletons2;
            int i4;
            String str7;
            String str8;
            String str9;
            double d8;
            String str10;
            Response response2;
            Object next;
            Long lValueOf;
            String str11;
            String string;
            String string2;
            String string3;
            s sVar2;
            String str12;
            long j4;
            in.swiggy.android.tejas.h hVar;
            String str13;
            String str14;
            String str15;
            CoroutineSingletons coroutineSingletons3;
            s sVar3;
            double d9;
            double d10;
            long j5;
            in.swiggy.android.tejas.f fVar;
            in.swiggy.android.tejas.f fVar2;
            int i5;
            String str16;
            double d11;
            ?? r7;
            long j6;
            String str17;
            int i6;
            double d12;
            in.swiggy.android.tejas.feature.menu.usecase.interfaces.a aVar3;
            in.swiggy.android.tejas.h hVar2;
            long j7;
            Object objA2;
            double d13;
            in.swiggy.android.menucommons.instrumentation.a aVar4;
            in.swiggy.android.tejas.f fVar3;
            int i7;
            long j8;
            Object objB;
            in.swiggy.android.tejas.f fVar4;
            String str18;
            double d14;
            in.swiggy.android.menupage.prefetch.b bVar;
            Response response3;
            com.swiggy.gandalf.widgets.v2.Response response4;
            Object obj2;
            boolean z2;
            s sVar4;
            in.swiggy.android.services.appdebuglogs.c cVar;
            String str19;
            long j9;
            int i8;
            LinkedHashMap linkedHashMapI;
            Long l2;
            Object objA3;
            kotlinx.coroutines.android.d dVar;
            AnonymousClass2 anonymousClass2;
            AnonymousClass1 anonymousClass1 = this;
            CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i9 = anonymousClass1.f56842l;
            String str20 = anonymousClass1.q;
            boolean z3 = anonymousClass1.o;
            PostableMenuRequest postableMenuRequest = anonymousClass1.n;
            String str21 = anonymousClass1.r;
            s sVar5 = anonymousClass1.f56843m;
            if (i9 != 0) {
                if (i9 == 1) {
                    long j10 = anonymousClass1.f56841k;
                    int i10 = anonymousClass1.f56840j;
                    double d15 = anonymousClass1.f56839i;
                    double d16 = anonymousClass1.f56838h;
                    str9 = (String) anonymousClass1.f56836f;
                    String str22 = anonymousClass1.f56835e;
                    aVar = anonymousClass1.f56834d;
                    str7 = anonymousClass1.f56833c;
                    LinkedHashMap linkedHashMap2 = anonymousClass1.b;
                    str8 = anonymousClass1.f56832a;
                    kotlin.l.b(obj);
                    d7 = d16;
                    z = z3;
                    str3 = "MenuPrefetchMeasurement";
                    j3 = j10;
                    linkedHashMap = linkedHashMap2;
                    d6 = d15;
                    str2 = str21;
                    sVar = sVar5;
                    i4 = i10;
                    objA = obj;
                    str6 = str22;
                    postableMenuRequest = postableMenuRequest;
                    coroutineSingletons2 = coroutineSingletons4;
                } else if (i9 == 2) {
                    long j11 = anonymousClass1.f56841k;
                    i5 = anonymousClass1.f56840j;
                    d10 = anonymousClass1.f56839i;
                    d14 = anonymousClass1.f56838h;
                    fVar4 = (in.swiggy.android.tejas.f) anonymousClass1.f56836f;
                    in.swiggy.android.menucommons.instrumentation.a aVar5 = anonymousClass1.f56834d;
                    str18 = anonymousClass1.f56833c;
                    kotlin.l.b(obj);
                    aVar2 = aVar5;
                    str3 = "MenuPrefetchMeasurement";
                    sVar2 = sVar5;
                    j8 = j11;
                    str14 = str21;
                    z = z3;
                    objB = obj;
                    coroutineSingletons3 = coroutineSingletons4;
                    d9 = d14;
                    str15 = str3;
                    str13 = str18;
                    sVar3 = sVar2;
                    fVar = (in.swiggy.android.tejas.f) objB;
                    fVar2 = fVar4;
                    j5 = j8;
                    if (fVar2 == null) {
                        in.swiggy.android.commons.utils.w.e(str15, "MENU_API_END source=network restaurant=" + str14 + " uptime=" + SystemClock.uptimeMillis());
                    }
                    if (aVar2 != null) {
                        sVar4 = sVar3;
                        cVar = sVar4.y1;
                        if (cVar != null) {
                            Intrinsics.l("menuApiInstrumentationReporter");
                            throw null;
                        }
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - j5;
                        if (!sVar4.t3) {
                            if (str14 == null) {
                                str19 = "";
                            } else {
                                str19 = str14;
                            }
                        } else if (str14 == null) {
                            str19 = "";
                        } else {
                            str19 = str14;
                        }
                        anonymousClass1.f56832a = null;
                        anonymousClass1.b = null;
                        anonymousClass1.f56833c = null;
                        anonymousClass1.f56834d = null;
                        anonymousClass1.f56835e = null;
                        anonymousClass1.f56836f = null;
                        anonymousClass1.f56837g = fVar;
                        anonymousClass1.f56838h = d9;
                        anonymousClass1.f56839i = d10;
                        anonymousClass1.f56840j = i5;
                        anonymousClass1.f56841k = j5;
                        anonymousClass1.f56842l = 4;
                        in.swiggy.android.services.appdebuglogs.a aVar6 = cVar.f64334a;
                        String str23 = aVar2.b;
                        j9 = j5;
                        i8 = i5;
                        linkedHashMapI = p0.i(new Pair("menu_api_source_type", aVar2.f56128a), new Pair("api_call_end_to_end_time", Long.valueOf(jElapsedRealtime)), new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str19));
                        l2 = aVar2.f56129c;
                        if (l2 != null) {
                            linkedHashMapI.put("time_to_api_call", Long.valueOf(l2.longValue()));
                        }
                        objA3 = aVar6.a("menu_api_source", str23, linkedHashMapI, anonymousClass1);
                        if (objA3 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                            objA3 = Unit.f87273a;
                        }
                        if (objA3 == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        i5 = i8;
                        j5 = j9;
                    } else {
                        sVar4 = sVar3;
                    }
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    dVar = kotlinx.coroutines.internal.m.f88127a;
                    anonymousClass2 = new AnonymousClass2(sVar4, fVar, z, null);
                    anonymousClass1.f56832a = null;
                    anonymousClass1.b = null;
                    anonymousClass1.f56833c = null;
                    anonymousClass1.f56834d = null;
                    anonymousClass1.f56835e = null;
                    anonymousClass1.f56836f = null;
                    anonymousClass1.f56837g = null;
                    anonymousClass1.f56838h = d9;
                    anonymousClass1.f56839i = d10;
                    anonymousClass1.f56840j = i5;
                    anonymousClass1.f56841k = j5;
                    anonymousClass1.f56842l = 5;
                    if (kotlinx.coroutines.n.D(dVar, anonymousClass2, anonymousClass1) == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                } else if (i9 == 3) {
                    long j12 = anonymousClass1.f56841k;
                    int i11 = anonymousClass1.f56840j;
                    d13 = anonymousClass1.f56839i;
                    i7 = i11;
                    d11 = anonymousClass1.f56838h;
                    fVar3 = (in.swiggy.android.tejas.f) anonymousClass1.f56836f;
                    aVar4 = anonymousClass1.f56834d;
                    String str24 = anonymousClass1.f56833c;
                    kotlin.l.b(obj);
                    str14 = str21;
                    z = z3;
                    str13 = str24;
                    sVar3 = sVar5;
                    coroutineSingletons3 = coroutineSingletons4;
                    str15 = "MenuPrefetchMeasurement";
                    j7 = j12;
                    objA2 = obj;
                    aVar2 = aVar4;
                    fVar = (in.swiggy.android.tejas.f) objA2;
                    d9 = d11;
                    i5 = i7;
                    d10 = d13;
                    j5 = j7;
                    fVar2 = fVar3;
                    if (fVar2 == null) {
                        in.swiggy.android.commons.utils.w.e(str15, "MENU_API_END source=network restaurant=" + str14 + " uptime=" + SystemClock.uptimeMillis());
                    }
                    if (aVar2 != null) {
                        sVar4 = sVar3;
                        cVar = sVar4.y1;
                        if (cVar != null) {
                            Intrinsics.l("menuApiInstrumentationReporter");
                            throw null;
                        }
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j5;
                        if (!sVar4.t3 && str13 != null && str13.length() != 0) {
                            str19 = str13;
                        } else if (str14 == null) {
                            str19 = "";
                        } else {
                            str19 = str14;
                        }
                        anonymousClass1.f56832a = null;
                        anonymousClass1.b = null;
                        anonymousClass1.f56833c = null;
                        anonymousClass1.f56834d = null;
                        anonymousClass1.f56835e = null;
                        anonymousClass1.f56836f = null;
                        anonymousClass1.f56837g = fVar;
                        anonymousClass1.f56838h = d9;
                        anonymousClass1.f56839i = d10;
                        anonymousClass1.f56840j = i5;
                        anonymousClass1.f56841k = j5;
                        anonymousClass1.f56842l = 4;
                        in.swiggy.android.services.appdebuglogs.a aVar7 = cVar.f64334a;
                        String str25 = aVar2.b;
                        j9 = j5;
                        i8 = i5;
                        linkedHashMapI = p0.i(new Pair("menu_api_source_type", aVar2.f56128a), new Pair("api_call_end_to_end_time", Long.valueOf(jElapsedRealtime2)), new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str19));
                        l2 = aVar2.f56129c;
                        if (l2 != null) {
                            linkedHashMapI.put("time_to_api_call", Long.valueOf(l2.longValue()));
                        }
                        objA3 = aVar7.a("menu_api_source", str25, linkedHashMapI, anonymousClass1);
                        if (objA3 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                            objA3 = Unit.f87273a;
                        }
                        if (objA3 == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        i5 = i8;
                        j5 = j9;
                    } else {
                        sVar4 = sVar3;
                    }
                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                    dVar = kotlinx.coroutines.internal.m.f88127a;
                    anonymousClass2 = new AnonymousClass2(sVar4, fVar, z, null);
                    anonymousClass1.f56832a = null;
                    anonymousClass1.b = null;
                    anonymousClass1.f56833c = null;
                    anonymousClass1.f56834d = null;
                    anonymousClass1.f56835e = null;
                    anonymousClass1.f56836f = null;
                    anonymousClass1.f56837g = null;
                    anonymousClass1.f56838h = d9;
                    anonymousClass1.f56839i = d10;
                    anonymousClass1.f56840j = i5;
                    anonymousClass1.f56841k = j5;
                    anonymousClass1.f56842l = 5;
                    if (kotlinx.coroutines.n.D(dVar, anonymousClass2, anonymousClass1) == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                } else if (i9 == 4) {
                    j5 = anonymousClass1.f56841k;
                    i5 = anonymousClass1.f56840j;
                    d10 = anonymousClass1.f56839i;
                    d9 = anonymousClass1.f56838h;
                    fVar = anonymousClass1.f56837g;
                    kotlin.l.b(obj);
                    z = z3;
                    sVar4 = sVar5;
                    coroutineSingletons3 = coroutineSingletons4;
                    kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                    dVar = kotlinx.coroutines.internal.m.f88127a;
                    anonymousClass2 = new AnonymousClass2(sVar4, fVar, z, null);
                    anonymousClass1.f56832a = null;
                    anonymousClass1.b = null;
                    anonymousClass1.f56833c = null;
                    anonymousClass1.f56834d = null;
                    anonymousClass1.f56835e = null;
                    anonymousClass1.f56836f = null;
                    anonymousClass1.f56837g = null;
                    anonymousClass1.f56838h = d9;
                    anonymousClass1.f56839i = d10;
                    anonymousClass1.f56840j = i5;
                    anonymousClass1.f56841k = j5;
                    anonymousClass1.f56842l = 5;
                    if (kotlinx.coroutines.n.D(dVar, anonymousClass2, anonymousClass1) == coroutineSingletons3) {
                        return coroutineSingletons3;
                    }
                } else {
                    if (i9 != 5) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                return Unit.f87273a;
            }
            coroutineSingletons = coroutineSingletons4;
            kotlin.l.b(obj);
            in.swiggy.koordinates.compass.core.b bVar2 = sVar5.Y;
            if (bVar2 == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            in.swiggy.koordinates.core.e eVar4 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar2).f85010f.getValue()).f84864a;
            double d17 = eVar4.f85061a;
            d2 = eVar4.b;
            String str26 = sVar5.v4() ? (String) sVar5.L.d().f87263a : null;
            String str27 = sVar5.r3;
            boolean z4 = sVar5.s3;
            if (str27 == null) {
                mapC = p0.c();
            } else {
                if (str27.length() <= 0) {
                    str27 = null;
                }
                if (str27 != null) {
                    mapC = p0.g(new Pair("source-widget-id", str27), new Pair("is-cached", String.valueOf(z4)));
                } else {
                    mapC = p0.c();
                }
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(mapC);
            Bundle bundle = sVar5.f57508a;
            if (bundle != null && (string3 = bundle.getString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE)) != null) {
                if (StringsKt.T(string3)) {
                    string3 = null;
                }
                if (string3 != null) {
                }
            }
            Bundle bundle2 = sVar5.f57508a;
            if (bundle2 != null && (string2 = bundle2.getString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_CROSS_SELL_FIXTURE_FILE)) != null) {
                if (StringsKt.T(string2)) {
                    string2 = null;
                }
                if (string2 != null) {
                }
            }
            Bundle bundle3 = sVar5.f57508a;
            if (bundle3 != null && (string = bundle3.getString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID)) != null) {
                if (StringsKt.T(string)) {
                    string = null;
                }
                if (string != null) {
                }
            }
            Bundle bundle4 = sVar5.f57508a;
            if (bundle4 == null) {
                d3 = d17;
            } else {
                if (!bundle4.containsKey("menuComparisonFixtureDelayMs")) {
                    bundle4 = null;
                }
                if (bundle4 != null) {
                    d3 = d17;
                    Long l3 = new Long(bundle4.getLong("menuComparisonFixtureDelayMs"));
                    if (l3.longValue() <= 0) {
                        l3 = null;
                    }
                    if (l3 != null) {
                        linkedHashMap3.put("menuComparisonFixtureDelayMs", String.valueOf(l3.longValue()));
                    }
                } else {
                    d3 = d17;
                }
            }
            if (sVar5.t3 && ((str11 = sVar5.u3) == null || str11.length() == 0)) {
                postableMenuRequest.K();
            }
            str = sVar5.u3;
            int i12 = (!z3 || !sVar5.w3 || anonymousClass1.p || sVar5.v3) ? 0 : 1;
            if (i12 != 0) {
                in.swiggy.android.perfmetrics.utils.a.a((!sVar5.t3 || str == null || str.length() == 0) ? "rest_id" : "resolve", "menu", "menu_listing_api");
                sVar5.v3 = true;
                sVar5.w3 = false;
                Iterator it = kotlin.collections.x.r(new String[]{sVar5.q3, sVar5.m3, sVar5.z4}).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Iterator it2 = it;
                    String str28 = (String) next;
                    if (str28 != null && !StringsKt.T(str28) && !str28.equals("-")) {
                        break;
                    }
                    it = it2;
                }
                String str29 = (String) next;
                if (str29 == null) {
                    str29 = "-";
                }
                String str30 = sVar5.z4;
                if (Intrinsics.e(str30, "-")) {
                    str30 = null;
                }
                Bundle bundle5 = sVar5.f57508a;
                long j13 = bundle5 != null ? bundle5.getLong("menu_nav_start_uptime_ms", -1L) : -1L;
                Long lValueOf2 = Long.valueOf(j13);
                if (j13 < 0) {
                    lValueOf2 = null;
                }
                if (lValueOf2 != null) {
                    lValueOf = Long.valueOf(SystemClock.uptimeMillis() - lValueOf2.longValue());
                } else {
                    in.swiggy.android.perfmetrics.b bVar3 = in.swiggy.android.perfmetrics.h.f62120a;
                    Long lA = in.swiggy.android.perfmetrics.h.a("menu");
                    lValueOf = lA != null ? Long.valueOf(SystemClock.uptimeMillis() - lA.longValue()) : null;
                }
                aVar = new in.swiggy.android.menucommons.instrumentation.a(lValueOf, str29, str30);
            } else {
                aVar = null;
            }
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            if (str20 != null) {
                boolean z5 = sVar5.t3;
                String str31 = anonymousClass1.r;
                if (z5) {
                    in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", "MENU_PREFETCH_MISS reason=seo_flow restaurant=" + str31 + " key=" + str20);
                } else {
                    if (com.facebook.appevents.j.O(sVar5.J4().getValue("menu_prefetch_enabled"), false)) {
                        dagger.a aVar8 = sVar5.p1;
                        if (aVar8 == null) {
                            Intrinsics.l("menuPrefetchService");
                            throw null;
                        }
                        Object obj3 = aVar8.get();
                        obj3.getClass();
                        in.swiggy.android.menupage.prefetch.c cVar2 = (in.swiggy.android.menupage.prefetch.c) obj3;
                        str3 = "MenuPrefetchMeasurement";
                        double d18 = d3;
                        z = z3;
                        in.swiggy.android.menupage.prefetch.a aVar9 = new in.swiggy.android.menupage.prefetch.a(str31, anonymousClass1.o, d18, d2, postableMenuRequest, str26, linkedHashMap3);
                        j3 = jElapsedRealtime3;
                        str6 = str31;
                        linkedHashMap = linkedHashMap3;
                        String str32 = str26;
                        i3 = i12;
                        str2 = str21;
                        sVar = sVar5;
                        d6 = d2;
                        cVar2.d(PaymentConstants.Event.SCREEN, aVar9);
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        JsonElement jsonTree = in.swiggy.android.tejas.commons.utils.a.a().f31976a.toJsonTree(aVar9);
                        jsonTree.getClass();
                        String strC = dVarA.c(in.swiggy.android.menupage.prefetch.c.a(jsonTree));
                        strC.getClass();
                        String strConcat = "menu:".concat(in.swiggy.android.menupage.prefetch.c.c(strC));
                        if (strConcat.equals(str20)) {
                            in.swiggy.android.commons.utils.w.e(str3, androidx.camera.camera2.internal.l.q("MENU_PREFETCH_MATCH restaurant=", str6, " key=", str20, " action=wait_for_result"));
                            anonymousClass1.f56832a = str32;
                            anonymousClass1.b = linkedHashMap;
                            anonymousClass1.f56833c = str;
                            anonymousClass1.f56834d = aVar;
                            anonymousClass1.f56835e = str6;
                            anonymousClass1.f56836f = str20;
                            anonymousClass1.f56837g = null;
                            anonymousClass1.f56838h = d18;
                            anonymousClass1.f56839i = d6;
                            anonymousClass1.f56840j = i3;
                            d7 = d18;
                            anonymousClass1.f56841k = j3;
                            anonymousClass1.f56842l = 1;
                            objA = !com.airbnb.lottie.compose.a.C(cVar2.f56484c, "menu_prefetch_enabled", false) ? null : cVar2.b.a(str20, anonymousClass1);
                            coroutineSingletons2 = coroutineSingletons;
                            if (objA == coroutineSingletons2) {
                                return coroutineSingletons2;
                            }
                            i4 = i3;
                            str7 = str;
                            str8 = str32;
                            str9 = str20;
                        } else {
                            d2 = d6;
                            StringBuilder sbW = defpackage.w.w("MENU_PREFETCH_MISS reason=request_mismatch restaurant=", str6, " prefetchKey=", str20, " expectedKey=");
                            sbW.append(strConcat);
                            in.swiggy.android.commons.utils.w.e(str3, sbW.toString());
                            d8 = d18;
                            str10 = str32;
                            coroutineSingletons2 = coroutineSingletons;
                            response2 = null;
                        }
                    } else {
                        in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", "MENU_PREFETCH_MISS reason=feature_flag_disabled restaurant=" + str31 + " key=" + str20);
                    }
                    coroutineSingletons = coroutineSingletons2;
                    aVar2 = aVar;
                    response = response2;
                    i2 = i3;
                    hVarB = null;
                    d5 = d8;
                    str4 = str10;
                    d4 = d2;
                    j2 = j3;
                    str5 = str;
                }
                j3 = jElapsedRealtime3;
                str2 = str21;
                str3 = "MenuPrefetchMeasurement";
                sVar = sVar5;
                str10 = str26;
                linkedHashMap = linkedHashMap3;
                coroutineSingletons2 = coroutineSingletons;
                response2 = null;
                i3 = i12;
                d8 = d3;
                z = z3;
                coroutineSingletons = coroutineSingletons2;
                aVar2 = aVar;
                response = response2;
                i2 = i3;
                hVarB = null;
                d5 = d8;
                str4 = str10;
                d4 = d2;
                j2 = j3;
                str5 = str;
            } else {
                double d19 = d3;
                z = z3;
                str2 = str21;
                str3 = "MenuPrefetchMeasurement";
                sVar = sVar5;
                linkedHashMap = linkedHashMap3;
                hVarB = null;
                str4 = str26;
                i2 = i12;
                aVar2 = aVar;
                d4 = d2;
                response = null;
                d5 = d19;
                str5 = str;
                j2 = jElapsedRealtime3;
            }
            if (response != null) {
                sVar2 = sVar;
                bVar = sVar2.x1;
                if (bVar != null) {
                    ?? r16 = hVarB;
                    Intrinsics.l("menuPrefetchResponseMapper");
                    throw r16;
                }
                if (response.isSuccessful()) {
                    response3 = response;
                    j4 = j2;
                    response4 = (com.swiggy.gandalf.widgets.v2.Response) response3.body();
                    if (response4 == null) {
                        in.swiggy.android.commons.utils.w.e(str3, "MENU_PREFETCH_RESPONSE_REJECTED reason=empty_body httpCode=" + response3.code());
                    } else {
                        try {
                            obj2 = (in.swiggy.android.tejas.feature.listing.l) bVar.f56482a.transform(response4);
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.e(str3, "MENU_PREFETCH_RESPONSE_REJECTED reason=transform_exception exception=".concat(e2.getClass().getSimpleName()));
                            obj2 = hVarB;
                        }
                        if (obj2 == null) {
                            in.swiggy.android.commons.utils.w.e(str3, "MENU_PREFETCH_RESPONSE_REJECTED reason=empty_transformed_listing");
                        } else {
                            hVarB = in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, obj2, Integer.valueOf(response3.code()), 2);
                        }
                        if (hVarB == null) {
                            int iCode = response3.code();
                            boolean zIsSuccessful = response3.isSuccessful();
                            if (response3.body() != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            str12 = str2;
                            StringBuilder sbW2 = defpackage.w.w("MENU_PREFETCH_MISS reason=response_unusable restaurant=", str12, " key=", str20, " httpCode=");
                            com.swiggy.gandalf.widgets.v2.h.B(sbW2, iCode, " successful=", zIsSuccessful, " hasBody=");
                            sbW2.append(z2);
                            in.swiggy.android.commons.utils.w.e(str3, sbW2.toString());
                        } else {
                            str12 = str2;
                            in.swiggy.android.commons.utils.w.e(str3, "MENU_PREFETCH_HIT restaurant=" + str12 + " key=" + str20);
                        }
                        hVar = hVarB;
                    }
                } else {
                    response3 = response;
                    j4 = j2;
                    in.swiggy.android.commons.utils.w.e(str3, "MENU_PREFETCH_RESPONSE_REJECTED reason=http_unsuccessful httpCode=" + response.code());
                }
                if (hVarB == null) {
                    int iCode2 = response3.code();
                    boolean zIsSuccessful2 = response3.isSuccessful();
                    if (response3.body() != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    str12 = str2;
                    StringBuilder sbW3 = defpackage.w.w("MENU_PREFETCH_MISS reason=response_unusable restaurant=", str12, " key=", str20, " httpCode=");
                    com.swiggy.gandalf.widgets.v2.h.B(sbW3, iCode2, " successful=", zIsSuccessful2, " hasBody=");
                    sbW3.append(z2);
                    in.swiggy.android.commons.utils.w.e(str3, sbW3.toString());
                } else {
                    str12 = str2;
                    in.swiggy.android.commons.utils.w.e(str3, "MENU_PREFETCH_HIT restaurant=" + str12 + " key=" + str20);
                }
                hVar = hVarB;
            } else {
                d4 = d4;
                i2 = i2;
                sVar2 = sVar;
                str12 = str2;
                hVarB = hVarB;
                j4 = j2;
                hVar = hVarB;
            }
            if (hVar != null) {
                str13 = str5;
                str14 = str12;
                str15 = str3;
                coroutineSingletons3 = coroutineSingletons;
                sVar3 = sVar2;
                d9 = d5;
                d10 = d4;
                j5 = j4;
                fVar = hVar;
                fVar2 = fVar;
                i5 = i2;
            } else if (sVar2.t3 || str5 == null || str5.length() == 0) {
                str16 = str5;
                d11 = d5;
                str14 = str12;
                r7 = hVarB;
                j6 = j4;
                str17 = str4;
                i6 = i2;
                coroutineSingletons3 = coroutineSingletons;
                d12 = d4;
                aVar3 = sVar2.g1;
                if (aVar3 != null) {
                    Intrinsics.l("getMenuListingUseCase");
                    throw null;
                }
                anonymousClass1.f56832a = r7;
                anonymousClass1.b = r7;
                anonymousClass1.f56833c = str16;
                anonymousClass1.f56834d = aVar2;
                anonymousClass1.f56835e = r7;
                anonymousClass1.f56836f = hVar;
                anonymousClass1.f56837g = r7;
                anonymousClass1.f56838h = d11;
                anonymousClass1.f56839i = d12;
                anonymousClass1.f56840j = i6;
                hVar2 = hVar;
                sVar3 = sVar2;
                j7 = j6;
                anonymousClass1.f56841k = j7;
                anonymousClass1.f56842l = 3;
                PostableMenuRequest postableMenuRequest2 = postableMenuRequest;
                str13 = str16;
                str15 = str3;
                objA2 = ((in.swiggy.android.menupage.usecase.a) aVar3).a(anonymousClass1.o, d11, d12, anonymousClass1.r, postableMenuRequest2, str17, linkedHashMap, anonymousClass1);
                anonymousClass1 = anonymousClass1;
                if (objA2 == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                d13 = d12;
                aVar4 = aVar2;
                fVar3 = hVar2;
                i7 = i6;
                aVar2 = aVar4;
                fVar = (in.swiggy.android.tejas.f) objA2;
                d9 = d11;
                i5 = i7;
                d10 = d13;
                j5 = j7;
                fVar2 = fVar3;
            } else {
                in.swiggy.android.tejas.feature.menu.usecase.interfaces.a aVar10 = sVar2.g1;
                if (aVar10 == null) {
                    Intrinsics.l("getMenuListingUseCase");
                    throw null;
                }
                ?? r11 = hVarB;
                anonymousClass1.f56832a = r11;
                anonymousClass1.b = r11;
                anonymousClass1.f56833c = str5;
                anonymousClass1.f56834d = aVar2;
                anonymousClass1.f56835e = r11;
                anonymousClass1.f56836f = hVar;
                anonymousClass1.f56837g = r11;
                anonymousClass1.f56838h = d5;
                double d20 = d4;
                anonymousClass1.f56839i = d20;
                anonymousClass1.f56840j = i2;
                long j14 = j4;
                anonymousClass1.f56841k = j14;
                anonymousClass1.f56842l = 2;
                String str33 = str5;
                str14 = str12;
                j8 = j14;
                int i13 = i2;
                coroutineSingletons3 = coroutineSingletons;
                objB = ((in.swiggy.android.menupage.usecase.a) aVar10).b(str33, anonymousClass1.o, d5, d20, str4, postableMenuRequest, anonymousClass1);
                double d21 = d5;
                if (objB == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                fVar4 = hVar;
                str18 = str33;
                d14 = d21;
                d10 = d20;
                i5 = i13;
                d9 = d14;
                str15 = str3;
                str13 = str18;
                sVar3 = sVar2;
                fVar = (in.swiggy.android.tejas.f) objB;
                fVar2 = fVar4;
                j5 = j8;
            }
            if (fVar2 == null) {
                in.swiggy.android.commons.utils.w.e(str15, "MENU_API_END source=network restaurant=" + str14 + " uptime=" + SystemClock.uptimeMillis());
            }
            if (aVar2 != null) {
                sVar4 = sVar3;
                cVar = sVar4.y1;
                if (cVar != null) {
                    Intrinsics.l("menuApiInstrumentationReporter");
                    throw null;
                }
                long jElapsedRealtime4 = SystemClock.elapsedRealtime() - j5;
                if (!sVar4.t3) {
                    if (str14 == null) {
                        str19 = "";
                    } else {
                        str19 = str14;
                    }
                } else if (str14 == null) {
                    str19 = "";
                } else {
                    str19 = str14;
                }
                anonymousClass1.f56832a = null;
                anonymousClass1.b = null;
                anonymousClass1.f56833c = null;
                anonymousClass1.f56834d = null;
                anonymousClass1.f56835e = null;
                anonymousClass1.f56836f = null;
                anonymousClass1.f56837g = fVar;
                anonymousClass1.f56838h = d9;
                anonymousClass1.f56839i = d10;
                anonymousClass1.f56840j = i5;
                anonymousClass1.f56841k = j5;
                anonymousClass1.f56842l = 4;
                in.swiggy.android.services.appdebuglogs.a aVar11 = cVar.f64334a;
                String str210 = aVar2.b;
                j9 = j5;
                i8 = i5;
                linkedHashMapI = p0.i(new Pair("menu_api_source_type", aVar2.f56128a), new Pair("api_call_end_to_end_time", Long.valueOf(jElapsedRealtime4)), new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str19));
                l2 = aVar2.f56129c;
                if (l2 != null) {
                    linkedHashMapI.put("time_to_api_call", Long.valueOf(l2.longValue()));
                }
                objA3 = aVar11.a("menu_api_source", str210, linkedHashMapI, anonymousClass1);
                if (objA3 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objA3 = Unit.f87273a;
                }
                if (objA3 == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                i5 = i8;
                j5 = j9;
            } else {
                sVar4 = sVar3;
            }
            kotlinx.coroutines.scheduling.e eVar5 = o0.f88175a;
            dVar = kotlinx.coroutines.internal.m.f88127a;
            anonymousClass2 = new AnonymousClass2(sVar4, fVar, z, null);
            anonymousClass1.f56832a = null;
            anonymousClass1.b = null;
            anonymousClass1.f56833c = null;
            anonymousClass1.f56834d = null;
            anonymousClass1.f56835e = null;
            anonymousClass1.f56836f = null;
            anonymousClass1.f56837g = null;
            anonymousClass1.f56838h = d9;
            anonymousClass1.f56839i = d10;
            anonymousClass1.f56840j = i5;
            anonymousClass1.f56841k = j5;
            anonymousClass1.f56842l = 5;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass2, anonymousClass1) == coroutineSingletons3) {
                return coroutineSingletons3;
            }
            return Unit.f87273a;
            Response response5 = (Response) objA;
            if (response5 == null) {
                in.swiggy.android.commons.utils.w.e(str3, "MENU_PREFETCH_MISS reason=result_unavailable restaurant=" + str6 + " key=" + str9);
            }
            int i14 = i4;
            str10 = str8;
            str = str7;
            i3 = i14;
            response2 = response5;
            d8 = d7;
            d2 = d6;
            coroutineSingletons = coroutineSingletons2;
            aVar2 = aVar;
            response = response2;
            i2 = i3;
            hVarB = null;
            d5 = d8;
            str4 = str10;
            d4 = d2;
            j2 = j3;
            str5 = str;
            if (response != null) {
                sVar2 = sVar;
                bVar = sVar2.x1;
                if (bVar != null) {
                    ?? r17 = hVarB;
                    Intrinsics.l("menuPrefetchResponseMapper");
                    throw r17;
                }
                if (response.isSuccessful()) {
                    response3 = response;
                    j4 = j2;
                    in.swiggy.android.commons.utils.w.e(str3, "MENU_PREFETCH_RESPONSE_REJECTED reason=http_unsuccessful httpCode=" + response.code());
                } else {
                    response3 = response;
                    j4 = j2;
                    response4 = (com.swiggy.gandalf.widgets.v2.Response) response3.body();
                    if (response4 == null) {
                        in.swiggy.android.commons.utils.w.e(str3, "MENU_PREFETCH_RESPONSE_REJECTED reason=empty_body httpCode=" + response3.code());
                    } else {
                        obj2 = (in.swiggy.android.tejas.feature.listing.l) bVar.f56482a.transform(response4);
                        if (obj2 == null) {
                            in.swiggy.android.commons.utils.w.e(str3, "MENU_PREFETCH_RESPONSE_REJECTED reason=empty_transformed_listing");
                        } else {
                            hVarB = in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, obj2, Integer.valueOf(response3.code()), 2);
                        }
                        if (hVarB == null) {
                            int iCode3 = response3.code();
                            boolean zIsSuccessful3 = response3.isSuccessful();
                            if (response3.body() != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            str12 = str2;
                            StringBuilder sbW4 = defpackage.w.w("MENU_PREFETCH_MISS reason=response_unusable restaurant=", str12, " key=", str20, " httpCode=");
                            com.swiggy.gandalf.widgets.v2.h.B(sbW4, iCode3, " successful=", zIsSuccessful3, " hasBody=");
                            sbW4.append(z2);
                            in.swiggy.android.commons.utils.w.e(str3, sbW4.toString());
                        } else {
                            str12 = str2;
                            in.swiggy.android.commons.utils.w.e(str3, "MENU_PREFETCH_HIT restaurant=" + str12 + " key=" + str20);
                        }
                        hVar = hVarB;
                    }
                }
                if (hVarB == null) {
                    int iCode4 = response3.code();
                    boolean zIsSuccessful4 = response3.isSuccessful();
                    if (response3.body() != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    str12 = str2;
                    StringBuilder sbW5 = defpackage.w.w("MENU_PREFETCH_MISS reason=response_unusable restaurant=", str12, " key=", str20, " httpCode=");
                    com.swiggy.gandalf.widgets.v2.h.B(sbW5, iCode4, " successful=", zIsSuccessful4, " hasBody=");
                    sbW5.append(z2);
                    in.swiggy.android.commons.utils.w.e(str3, sbW5.toString());
                } else {
                    str12 = str2;
                    in.swiggy.android.commons.utils.w.e(str3, "MENU_PREFETCH_HIT restaurant=" + str12 + " key=" + str20);
                }
                hVar = hVarB;
            } else {
                d4 = d4;
                i2 = i2;
                sVar2 = sVar;
                str12 = str2;
                hVarB = hVarB;
                j4 = j2;
                hVar = hVarB;
            }
            if (hVar != null) {
                if (sVar2.t3) {
                }
                str16 = str5;
                d11 = d5;
                str14 = str12;
                r7 = hVarB;
                j6 = j4;
                str17 = str4;
                i6 = i2;
                coroutineSingletons3 = coroutineSingletons;
                d12 = d4;
                aVar3 = sVar2.g1;
                if (aVar3 != null) {
                    Intrinsics.l("getMenuListingUseCase");
                    throw null;
                }
                anonymousClass1.f56832a = r7;
                anonymousClass1.b = r7;
                anonymousClass1.f56833c = str16;
                anonymousClass1.f56834d = aVar2;
                anonymousClass1.f56835e = r7;
                anonymousClass1.f56836f = hVar;
                anonymousClass1.f56837g = r7;
                anonymousClass1.f56838h = d11;
                anonymousClass1.f56839i = d12;
                anonymousClass1.f56840j = i6;
                hVar2 = hVar;
                sVar3 = sVar2;
                j7 = j6;
                anonymousClass1.f56841k = j7;
                anonymousClass1.f56842l = 3;
                PostableMenuRequest postableMenuRequest3 = postableMenuRequest;
                str13 = str16;
                str15 = str3;
                objA2 = ((in.swiggy.android.menupage.usecase.a) aVar3).a(anonymousClass1.o, d11, d12, anonymousClass1.r, postableMenuRequest3, str17, linkedHashMap, anonymousClass1);
                anonymousClass1 = anonymousClass1;
                if (objA2 == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                d13 = d12;
                aVar4 = aVar2;
                fVar3 = hVar2;
                i7 = i6;
                aVar2 = aVar4;
                fVar = (in.swiggy.android.tejas.f) objA2;
                d9 = d11;
                i5 = i7;
                d10 = d13;
                j5 = j7;
                fVar2 = fVar3;
            } else {
                str13 = str5;
                str14 = str12;
                str15 = str3;
                coroutineSingletons3 = coroutineSingletons;
                sVar3 = sVar2;
                d9 = d5;
                d10 = d4;
                j5 = j4;
                fVar = hVar;
                fVar2 = fVar;
                i5 = i2;
            }
            if (fVar2 == null) {
                in.swiggy.android.commons.utils.w.e(str15, "MENU_API_END source=network restaurant=" + str14 + " uptime=" + SystemClock.uptimeMillis());
            }
            if (aVar2 != null) {
                sVar4 = sVar3;
                cVar = sVar4.y1;
                if (cVar != null) {
                    Intrinsics.l("menuApiInstrumentationReporter");
                    throw null;
                }
                long jElapsedRealtime5 = SystemClock.elapsedRealtime() - j5;
                if (!sVar4.t3) {
                    if (str14 == null) {
                        str19 = "";
                    } else {
                        str19 = str14;
                    }
                } else if (str14 == null) {
                    str19 = "";
                } else {
                    str19 = str14;
                }
                anonymousClass1.f56832a = null;
                anonymousClass1.b = null;
                anonymousClass1.f56833c = null;
                anonymousClass1.f56834d = null;
                anonymousClass1.f56835e = null;
                anonymousClass1.f56836f = null;
                anonymousClass1.f56837g = fVar;
                anonymousClass1.f56838h = d9;
                anonymousClass1.f56839i = d10;
                anonymousClass1.f56840j = i5;
                anonymousClass1.f56841k = j5;
                anonymousClass1.f56842l = 4;
                in.swiggy.android.services.appdebuglogs.a aVar12 = cVar.f64334a;
                String str211 = aVar2.b;
                j9 = j5;
                i8 = i5;
                linkedHashMapI = p0.i(new Pair("menu_api_source_type", aVar2.f56128a), new Pair("api_call_end_to_end_time", Long.valueOf(jElapsedRealtime5)), new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str19));
                l2 = aVar2.f56129c;
                if (l2 != null) {
                    linkedHashMapI.put("time_to_api_call", Long.valueOf(l2.longValue()));
                }
                objA3 = aVar12.a("menu_api_source", str211, linkedHashMapI, anonymousClass1);
                if (objA3 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objA3 = Unit.f87273a;
                }
                if (objA3 == coroutineSingletons3) {
                    return coroutineSingletons3;
                }
                i5 = i8;
                j5 = j9;
            } else {
                sVar4 = sVar3;
            }
            kotlinx.coroutines.scheduling.e eVar6 = o0.f88175a;
            dVar = kotlinx.coroutines.internal.m.f88127a;
            anonymousClass2 = new AnonymousClass2(sVar4, fVar, z, null);
            anonymousClass1.f56832a = null;
            anonymousClass1.b = null;
            anonymousClass1.f56833c = null;
            anonymousClass1.f56834d = null;
            anonymousClass1.f56835e = null;
            anonymousClass1.f56836f = null;
            anonymousClass1.f56837g = null;
            anonymousClass1.f56838h = d9;
            anonymousClass1.f56839i = d10;
            anonymousClass1.f56840j = i5;
            anonymousClass1.f56841k = j5;
            anonymousClass1.f56842l = 5;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass2, anonymousClass1) == coroutineSingletons3) {
                return coroutineSingletons3;
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFragmentViewModel$fetchMenuListing$3(s sVar, PostableMenuRequest postableMenuRequest, boolean z, boolean z2, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = sVar;
        this.f56827c = postableMenuRequest;
        this.f56828d = z;
        this.f56829e = z2;
        this.f56830f = str;
        this.f56831g = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFragmentViewModel$fetchMenuListing$3(this.b, this.f56827c, this.f56828d, this.f56829e, this.f56830f, this.f56831g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFragmentViewModel$fetchMenuListing$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56826a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f56827c, this.f56828d, this.f56829e, this.f56830f, this.f56831g, null);
            this.f56826a = 1;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
