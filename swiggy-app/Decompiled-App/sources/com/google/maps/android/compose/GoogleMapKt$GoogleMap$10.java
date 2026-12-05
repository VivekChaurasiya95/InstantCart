package com.google.maps.android.compose;

import android.os.Parcel;
import android.os.RemoteException;
import androidx.compose.foundation.layout.a2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import in.swiggy.android.mvvm.home.e1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.google.maps.android.compose.GoogleMapKt$GoogleMap$10", f = "GoogleMap.kt", l = {219, 231}, m = "invokeSuspend")
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GoogleMapKt$GoogleMap$10 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f23297a;
    public MapView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.runtime.internal.f f23298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f23299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MapView f23301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.q f23302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ n f23303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f23304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h1 f23305j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h1 f23306k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h1 f23307l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h1 f23308m;
    public final /* synthetic */ h1 n;
    public final /* synthetic */ h1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleMapKt$GoogleMap$10(MapView mapView, androidx.compose.runtime.q qVar, n nVar, int i2, h1 h1Var, h1 h1Var2, h1 h1Var3, h1 h1Var4, h1 h1Var5, h1 h1Var6, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f23301f = mapView;
        this.f23302g = qVar;
        this.f23303h = nVar;
        this.f23304i = i2;
        this.f23305j = h1Var;
        this.f23306k = h1Var2;
        this.f23307l = h1Var3;
        this.f23308m = h1Var4;
        this.n = h1Var5;
        this.o = h1Var6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GoogleMapKt$GoogleMap$10(this.f23301f, this.f23302g, this.f23303h, this.f23304i, this.f23305j, this.f23306k, this.f23307l, this.f23308m, this.n, this.o, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleMapKt$GoogleMap$10) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        androidx.compose.runtime.internal.f fVar;
        androidx.compose.runtime.q qVar;
        MapView mapView;
        Object objA;
        androidx.compose.runtime.s sVar;
        androidx.compose.runtime.p pVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f23300e;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                final n nVar = this.f23303h;
                final int i3 = this.f23304i;
                final h1 h1Var = this.f23305j;
                final h1 h1Var2 = this.f23306k;
                final h1 h1Var3 = this.f23307l;
                final h1 h1Var4 = this.f23308m;
                final h1 h1Var5 = this.n;
                final h1 h1Var6 = this.o;
                fVar = new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>(i3, h1Var, h1Var2, h1Var3, h1Var4, h1Var5, h1Var6) { // from class: com.google.maps.android.compose.GoogleMapKt$GoogleMap$10$1$1

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ h1 f23309c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ h1 f23310d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ h1 f23311e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ h1 f23312f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ h1 f23313g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    public final /* synthetic */ h1 f23314h;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.f23309c = h1Var;
                        this.f23310d = h1Var2;
                        this.f23311e = h1Var3;
                        this.f23312f = h1Var4;
                        this.f23313g = h1Var5;
                        this.f23314h = h1Var6;
                    }

                    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
                    /* JADX WARN: Code duplicated, block: B:12:0x007a  */
                    /* JADX WARN: Code duplicated, block: B:14:0x0081  */
                    /* JADX WARN: Code duplicated, block: B:15:0x008a  */
                    /* JADX WARN: Code duplicated, block: B:19:0x01b8  */
                    /* JADX WARN: Code duplicated, block: B:22:0x01c2  */
                    /* JADX WARN: Code duplicated, block: B:24:0x01c6  */
                    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        c cVar;
                        a2 a2Var;
                        q qVar2;
                        t tVar;
                        i0 i0Var;
                        androidx.compose.runtime.a aVar;
                        final com.google.android.gms.maps.g gVar;
                        androidx.compose.ui.unit.d dVar;
                        LayoutDirection layoutDirection;
                        final MapUpdaterKt$MapUpdater$1 mapUpdaterKt$MapUpdater$1;
                        n nVar2;
                        Function2 function2;
                        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                        if ((((Number) obj3).intValue() & 11) == 2) {
                            i0 i0Var2 = (i0) mVar;
                            if (i0Var2.I()) {
                                i0Var2.c0();
                            } else {
                                cVar = (c) this.f23309c.getValue();
                                a2Var = (a2) this.f23310d.getValue();
                                if (this.f23311e.getValue() == null) {
                                    defpackage.e.c();
                                    return null;
                                }
                                qVar2 = (q) this.f23312f.getValue();
                                tVar = (t) this.f23313g.getValue();
                                i0Var = (i0) mVar;
                                i0Var.k0(2146556458);
                                aVar = i0Var.f6539a;
                                gVar = ((m) aVar).f23411d;
                                dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                                layoutDirection = (LayoutDirection) i0Var.k(i1.n);
                                nVar2 = this.b;
                                mapUpdaterKt$MapUpdater$1 = new MapUpdaterKt$MapUpdater$1(gVar, cVar, nVar2, dVar, layoutDirection);
                                i0Var.k0(1886828752);
                                if (aVar instanceof m) {
                                    androidx.compose.runtime.t.m();
                                    throw null;
                                }
                                i0Var.h0();
                                if (i0Var.S) {
                                    i0Var.l(new Function0<s>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$$inlined$ComposeNode$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return mapUpdaterKt$MapUpdater$1.invoke();
                                        }
                                    });
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.s(i0Var, dVar, MapUpdaterKt$MapUpdater$2$1.b);
                                androidx.compose.runtime.j.s(i0Var, layoutDirection, MapUpdaterKt$MapUpdater$2$2.b);
                                androidx.compose.runtime.j.s(i0Var, null, MapUpdaterKt$MapUpdater$2$3.b);
                                androidx.compose.runtime.j.r(i0Var, null, new Function2<s, Object, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$4
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        s sVar2 = (s) obj4;
                                        if (obj5 != null) {
                                            defpackage.e.c();
                                            return null;
                                        }
                                        sVar2.getClass();
                                        com.google.android.gms.maps.internal.d dVar2 = gVar.f21190a;
                                        try {
                                            Parcel parcelZza = dVar2.zza();
                                            zzc.zzg(parcelZza, null);
                                            dVar2.zzc(24, parcelZza);
                                            return Unit.f87273a;
                                        } catch (RemoteException e2) {
                                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                            return null;
                                        }
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(qVar2.f23420a), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$5
                                    {
                                        super(2);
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
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        com.google.android.gms.maps.g gVar2 = gVar;
                                        gVar2.getClass();
                                        try {
                                            com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                            Parcel parcelZza = dVar2.zza();
                                            int i4 = zzc.zza;
                                            parcelZza.writeInt(zBooleanValue ? 1 : 0);
                                            dVar2.zzc(41, parcelZza);
                                            return Unit.f87273a;
                                        } catch (RemoteException e2) {
                                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                            return null;
                                        }
                                    }
                                });
                                Boolean bool = Boolean.FALSE;
                                androidx.compose.runtime.j.r(i0Var, bool, new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$6
                                    {
                                        super(2);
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
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        com.google.android.gms.maps.g gVar2 = gVar;
                                        gVar2.getClass();
                                        try {
                                            com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                            Parcel parcelZza = dVar2.zza();
                                            int i4 = zzc.zza;
                                            parcelZza.writeInt(zBooleanValue ? 1 : 0);
                                            Parcel parcelZzJ = dVar2.zzJ(20, parcelZza);
                                            zzc.zzh(parcelZzJ);
                                            parcelZzJ.recycle();
                                            return Unit.f87273a;
                                        } catch (RemoteException e2) {
                                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                            return null;
                                        }
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, bool, new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$7
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        gVar.k(zBooleanValue);
                                        return Unit.f87273a;
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, bool, new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$8
                                    {
                                        super(2);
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
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        com.google.android.gms.maps.g gVar2 = gVar;
                                        gVar2.getClass();
                                        try {
                                            com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                            Parcel parcelZza = dVar2.zza();
                                            int i4 = zzc.zza;
                                            parcelZza.writeInt(zBooleanValue ? 1 : 0);
                                            dVar2.zzc(18, parcelZza);
                                            return Unit.f87273a;
                                        } catch (RemoteException e2) {
                                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                            return null;
                                        }
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, null, new Function2<s, LatLngBounds, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$9
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        LatLngBounds latLngBounds = (LatLngBounds) obj5;
                                        ((s) obj4).getClass();
                                        com.google.android.gms.maps.g gVar2 = gVar;
                                        gVar2.getClass();
                                        try {
                                            com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                            Parcel parcelZza = dVar2.zza();
                                            zzc.zze(parcelZza, latLngBounds);
                                            dVar2.zzc(95, parcelZza);
                                            return Unit.f87273a;
                                        } catch (RemoteException e2) {
                                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                            return null;
                                        }
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, qVar2.b, new Function2<s, MapStyleOptions, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$10
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        ((s) obj4).getClass();
                                        gVar.j((MapStyleOptions) obj5);
                                        return Unit.f87273a;
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, qVar2.f23421c, new Function2<s, MapType, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$11
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        MapType mapType = (MapType) obj5;
                                        ((s) obj4).getClass();
                                        mapType.getClass();
                                        int value = mapType.getValue();
                                        com.google.android.gms.maps.g gVar2 = gVar;
                                        gVar2.getClass();
                                        try {
                                            com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                            Parcel parcelZza = dVar2.zza();
                                            parcelZza.writeInt(value);
                                            dVar2.zzc(16, parcelZza);
                                            return Unit.f87273a;
                                        } catch (RemoteException e2) {
                                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                            return null;
                                        }
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Float.valueOf(qVar2.f23422d), new Function2<s, Float, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$12
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        float fFloatValue = ((Number) obj5).floatValue();
                                        ((s) obj4).getClass();
                                        com.google.android.gms.maps.g gVar2 = gVar;
                                        gVar2.getClass();
                                        try {
                                            com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                            Parcel parcelZza = dVar2.zza();
                                            parcelZza.writeFloat(fFloatValue);
                                            dVar2.zzc(93, parcelZza);
                                            return Unit.f87273a;
                                        } catch (RemoteException e2) {
                                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                            return null;
                                        }
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Float.valueOf(qVar2.f23423e), new Function2<s, Float, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$13
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        float fFloatValue = ((Number) obj5).floatValue();
                                        ((s) obj4).getClass();
                                        com.google.android.gms.maps.g gVar2 = gVar;
                                        gVar2.getClass();
                                        try {
                                            com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                            Parcel parcelZza = dVar2.zza();
                                            parcelZza.writeFloat(fFloatValue);
                                            dVar2.zzc(92, parcelZza);
                                            return Unit.f87273a;
                                        } catch (RemoteException e2) {
                                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                            return null;
                                        }
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, a2Var, new Function2<s, a2, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$14
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        s sVar2 = (s) obj4;
                                        a2 a2Var2 = (a2) obj5;
                                        sVar2.getClass();
                                        a2Var2.getClass();
                                        androidx.compose.ui.unit.d dVar2 = sVar2.f23426c;
                                        gVar.q(dVar2.S(a2Var2.b(sVar2.f23427d)), dVar2.S(a2Var2.d()), dVar2.S(a2Var2.c(sVar2.f23427d)), dVar2.S(a2Var2.a()));
                                        return Unit.f87273a;
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23429a), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$15
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        gVar.h().E(zBooleanValue);
                                        return Unit.f87273a;
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.b), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$16
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        gVar.h().F(zBooleanValue);
                                        return Unit.f87273a;
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23430c), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$17
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        gVar.h().G(zBooleanValue);
                                        return Unit.f87273a;
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23431d), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$18
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        gVar.h().H(zBooleanValue);
                                        return Unit.f87273a;
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23432e), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$19
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        e1 e1VarH = gVar.h();
                                        e1VarH.getClass();
                                        try {
                                            com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) e1VarH.f57568a;
                                            Parcel parcelZza = bVar.zza();
                                            int i4 = zzc.zza;
                                            parcelZza.writeInt(zBooleanValue ? 1 : 0);
                                            bVar.zzc(7, parcelZza);
                                            return Unit.f87273a;
                                        } catch (RemoteException e2) {
                                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                            return null;
                                        }
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23433f), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$20
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        gVar.h().I(zBooleanValue);
                                        return Unit.f87273a;
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23434g), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$21
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        gVar.h().J(zBooleanValue);
                                        return Unit.f87273a;
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23435h), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$22
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        e1 e1VarH = gVar.h();
                                        e1VarH.getClass();
                                        try {
                                            com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) e1VarH.f57568a;
                                            Parcel parcelZza = bVar.zza();
                                            int i4 = zzc.zza;
                                            parcelZza.writeInt(zBooleanValue ? 1 : 0);
                                            bVar.zzc(6, parcelZza);
                                            return Unit.f87273a;
                                        } catch (RemoteException e2) {
                                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                            return null;
                                        }
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23436i), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$23
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        gVar.h().K(zBooleanValue);
                                        return Unit.f87273a;
                                    }
                                });
                                androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23437j), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$24
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        ((s) obj4).getClass();
                                        gVar.h().L(zBooleanValue);
                                        return Unit.f87273a;
                                    }
                                });
                                androidx.compose.runtime.j.s(i0Var, cVar, MapUpdaterKt$MapUpdater$2$25.b);
                                androidx.compose.runtime.j.s(i0Var, nVar2, MapUpdaterKt$MapUpdater$2$26.b);
                                i0Var.s(true);
                                i0Var.s(false);
                                i0Var.s(false);
                                function2 = (Function2) this.f23314h.getValue();
                                if (function2 != null) {
                                    function2.invoke(i0Var, 0);
                                }
                            }
                        } else {
                            cVar = (c) this.f23309c.getValue();
                            a2Var = (a2) this.f23310d.getValue();
                            if (this.f23311e.getValue() == null) {
                                defpackage.e.c();
                                return null;
                            }
                            qVar2 = (q) this.f23312f.getValue();
                            tVar = (t) this.f23313g.getValue();
                            i0Var = (i0) mVar;
                            i0Var.k0(2146556458);
                            aVar = i0Var.f6539a;
                            gVar = ((m) aVar).f23411d;
                            dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                            layoutDirection = (LayoutDirection) i0Var.k(i1.n);
                            nVar2 = this.b;
                            mapUpdaterKt$MapUpdater$1 = new MapUpdaterKt$MapUpdater$1(gVar, cVar, nVar2, dVar, layoutDirection);
                            i0Var.k0(1886828752);
                            if (aVar instanceof m) {
                                androidx.compose.runtime.t.m();
                                throw null;
                            }
                            i0Var.h0();
                            if (i0Var.S) {
                                i0Var.l(new Function0<s>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return mapUpdaterKt$MapUpdater$1.invoke();
                                    }
                                });
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.s(i0Var, dVar, MapUpdaterKt$MapUpdater$2$1.b);
                            androidx.compose.runtime.j.s(i0Var, layoutDirection, MapUpdaterKt$MapUpdater$2$2.b);
                            androidx.compose.runtime.j.s(i0Var, null, MapUpdaterKt$MapUpdater$2$3.b);
                            androidx.compose.runtime.j.r(i0Var, null, new Function2<s, Object, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$4
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    s sVar2 = (s) obj4;
                                    if (obj5 != null) {
                                        defpackage.e.c();
                                        return null;
                                    }
                                    sVar2.getClass();
                                    com.google.android.gms.maps.internal.d dVar2 = gVar.f21190a;
                                    try {
                                        Parcel parcelZza = dVar2.zza();
                                        zzc.zzg(parcelZza, null);
                                        dVar2.zzc(24, parcelZza);
                                        return Unit.f87273a;
                                    } catch (RemoteException e2) {
                                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                        return null;
                                    }
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(qVar2.f23420a), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$5
                                {
                                    super(2);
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
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    com.google.android.gms.maps.g gVar2 = gVar;
                                    gVar2.getClass();
                                    try {
                                        com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                        Parcel parcelZza = dVar2.zza();
                                        int i4 = zzc.zza;
                                        parcelZza.writeInt(zBooleanValue ? 1 : 0);
                                        dVar2.zzc(41, parcelZza);
                                        return Unit.f87273a;
                                    } catch (RemoteException e2) {
                                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                        return null;
                                    }
                                }
                            });
                            Boolean bool2 = Boolean.FALSE;
                            androidx.compose.runtime.j.r(i0Var, bool2, new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$6
                                {
                                    super(2);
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
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    com.google.android.gms.maps.g gVar2 = gVar;
                                    gVar2.getClass();
                                    try {
                                        com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                        Parcel parcelZza = dVar2.zza();
                                        int i4 = zzc.zza;
                                        parcelZza.writeInt(zBooleanValue ? 1 : 0);
                                        Parcel parcelZzJ = dVar2.zzJ(20, parcelZza);
                                        zzc.zzh(parcelZzJ);
                                        parcelZzJ.recycle();
                                        return Unit.f87273a;
                                    } catch (RemoteException e2) {
                                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                        return null;
                                    }
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, bool2, new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$7
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    gVar.k(zBooleanValue);
                                    return Unit.f87273a;
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, bool2, new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$8
                                {
                                    super(2);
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
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    com.google.android.gms.maps.g gVar2 = gVar;
                                    gVar2.getClass();
                                    try {
                                        com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                        Parcel parcelZza = dVar2.zza();
                                        int i4 = zzc.zza;
                                        parcelZza.writeInt(zBooleanValue ? 1 : 0);
                                        dVar2.zzc(18, parcelZza);
                                        return Unit.f87273a;
                                    } catch (RemoteException e2) {
                                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                        return null;
                                    }
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, null, new Function2<s, LatLngBounds, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$9
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    LatLngBounds latLngBounds = (LatLngBounds) obj5;
                                    ((s) obj4).getClass();
                                    com.google.android.gms.maps.g gVar2 = gVar;
                                    gVar2.getClass();
                                    try {
                                        com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                        Parcel parcelZza = dVar2.zza();
                                        zzc.zze(parcelZza, latLngBounds);
                                        dVar2.zzc(95, parcelZza);
                                        return Unit.f87273a;
                                    } catch (RemoteException e2) {
                                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                        return null;
                                    }
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, qVar2.b, new Function2<s, MapStyleOptions, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$10
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    ((s) obj4).getClass();
                                    gVar.j((MapStyleOptions) obj5);
                                    return Unit.f87273a;
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, qVar2.f23421c, new Function2<s, MapType, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$11
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    MapType mapType = (MapType) obj5;
                                    ((s) obj4).getClass();
                                    mapType.getClass();
                                    int value = mapType.getValue();
                                    com.google.android.gms.maps.g gVar2 = gVar;
                                    gVar2.getClass();
                                    try {
                                        com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                        Parcel parcelZza = dVar2.zza();
                                        parcelZza.writeInt(value);
                                        dVar2.zzc(16, parcelZza);
                                        return Unit.f87273a;
                                    } catch (RemoteException e2) {
                                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                        return null;
                                    }
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Float.valueOf(qVar2.f23422d), new Function2<s, Float, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$12
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    float fFloatValue = ((Number) obj5).floatValue();
                                    ((s) obj4).getClass();
                                    com.google.android.gms.maps.g gVar2 = gVar;
                                    gVar2.getClass();
                                    try {
                                        com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                        Parcel parcelZza = dVar2.zza();
                                        parcelZza.writeFloat(fFloatValue);
                                        dVar2.zzc(93, parcelZza);
                                        return Unit.f87273a;
                                    } catch (RemoteException e2) {
                                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                        return null;
                                    }
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Float.valueOf(qVar2.f23423e), new Function2<s, Float, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$13
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    float fFloatValue = ((Number) obj5).floatValue();
                                    ((s) obj4).getClass();
                                    com.google.android.gms.maps.g gVar2 = gVar;
                                    gVar2.getClass();
                                    try {
                                        com.google.android.gms.maps.internal.d dVar2 = gVar2.f21190a;
                                        Parcel parcelZza = dVar2.zza();
                                        parcelZza.writeFloat(fFloatValue);
                                        dVar2.zzc(92, parcelZza);
                                        return Unit.f87273a;
                                    } catch (RemoteException e2) {
                                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                        return null;
                                    }
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, a2Var, new Function2<s, a2, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$14
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    s sVar2 = (s) obj4;
                                    a2 a2Var2 = (a2) obj5;
                                    sVar2.getClass();
                                    a2Var2.getClass();
                                    androidx.compose.ui.unit.d dVar2 = sVar2.f23426c;
                                    gVar.q(dVar2.S(a2Var2.b(sVar2.f23427d)), dVar2.S(a2Var2.d()), dVar2.S(a2Var2.c(sVar2.f23427d)), dVar2.S(a2Var2.a()));
                                    return Unit.f87273a;
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23429a), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$15
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    gVar.h().E(zBooleanValue);
                                    return Unit.f87273a;
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.b), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$16
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    gVar.h().F(zBooleanValue);
                                    return Unit.f87273a;
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23430c), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$17
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    gVar.h().G(zBooleanValue);
                                    return Unit.f87273a;
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23431d), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$18
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    gVar.h().H(zBooleanValue);
                                    return Unit.f87273a;
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23432e), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$19
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    e1 e1VarH = gVar.h();
                                    e1VarH.getClass();
                                    try {
                                        com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) e1VarH.f57568a;
                                        Parcel parcelZza = bVar.zza();
                                        int i4 = zzc.zza;
                                        parcelZza.writeInt(zBooleanValue ? 1 : 0);
                                        bVar.zzc(7, parcelZza);
                                        return Unit.f87273a;
                                    } catch (RemoteException e2) {
                                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                        return null;
                                    }
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23433f), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$20
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    gVar.h().I(zBooleanValue);
                                    return Unit.f87273a;
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23434g), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$21
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    gVar.h().J(zBooleanValue);
                                    return Unit.f87273a;
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23435h), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$22
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    e1 e1VarH = gVar.h();
                                    e1VarH.getClass();
                                    try {
                                        com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) e1VarH.f57568a;
                                        Parcel parcelZza = bVar.zza();
                                        int i4 = zzc.zza;
                                        parcelZza.writeInt(zBooleanValue ? 1 : 0);
                                        bVar.zzc(6, parcelZza);
                                        return Unit.f87273a;
                                    } catch (RemoteException e2) {
                                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                        return null;
                                    }
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23436i), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$23
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    gVar.h().K(zBooleanValue);
                                    return Unit.f87273a;
                                }
                            });
                            androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(tVar.f23437j), new Function2<s, Boolean, Unit>() { // from class: com.google.maps.android.compose.MapUpdaterKt$MapUpdater$2$24
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    ((s) obj4).getClass();
                                    gVar.h().L(zBooleanValue);
                                    return Unit.f87273a;
                                }
                            });
                            androidx.compose.runtime.j.s(i0Var, cVar, MapUpdaterKt$MapUpdater$2$25.b);
                            androidx.compose.runtime.j.s(i0Var, nVar2, MapUpdaterKt$MapUpdater$2$26.b);
                            i0Var.s(true);
                            i0Var.s(false);
                            i0Var.s(false);
                            function2 = (Function2) this.f23314h.getValue();
                            if (function2 != null) {
                                function2.invoke(i0Var, 0);
                            }
                        }
                        return Unit.f87273a;
                    }
                }, true, 102586552);
                qVar = this.f23302g;
                this.f23297a = qVar;
                mapView = this.f23301f;
                this.b = mapView;
                this.f23298c = fVar;
                this.f23300e = 1;
                kotlin.coroutines.j jVar = new kotlin.coroutines.j(kotlin.coroutines.intrinsics.a.c(this));
                mapView.a(new j(jVar));
                objA = jVar.a();
                if (objA != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pVar = (androidx.compose.runtime.p) this.f23297a;
                try {
                    kotlin.l.b(obj);
                    throw new KotlinNothingValueException();
                } catch (Throwable th) {
                    th = th;
                    pVar.dispose();
                    throw th;
                }
            }
            fVar = this.f23298c;
            MapView mapView2 = this.b;
            qVar = (androidx.compose.runtime.q) this.f23297a;
            kotlin.l.b(obj);
            mapView = mapView2;
            objA = obj;
            this.f23297a = sVar;
            this.b = null;
            this.f23298c = null;
            this.f23300e = 2;
            if (kotlinx.coroutines.n.f(this) != coroutineSingletons) {
                pVar = sVar;
                throw new KotlinNothingValueException();
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            pVar = sVar;
            pVar.dispose();
            throw th;
        }
        sVar = new androidx.compose.runtime.s(qVar, new m((com.google.android.gms.maps.g) objA, mapView));
        sVar.b(fVar);
    }
}
