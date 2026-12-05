package in.swiggy.android.dash.tracking;

import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.animation.DecelerateInterpolator;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import androidx.lifecycle.MutableLiveData;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.play.core.splitinstall.o;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.dash.bulletText.BulletTextFragment;
import in.swiggy.android.dash.orderdetails.OrderDetailsFragment;
import in.swiggy.android.dash.orderdetails.viewmodels.c0;
import in.swiggy.android.dash.orderdetails.viewmodels.u;
import in.swiggy.android.dash.timeline.list.viewModel.y;
import in.swiggy.android.dash.tracking.map.MapViewModel;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardRequest;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardRequestMetadata;
import in.swiggy.android.tejas.feature.order.model.network.DashLocation;
import in.swiggy.android.tejas.feature.timeline.model.BulletTextDialogueData;
import in.swiggy.android.tejas.feature.timeline.model.DashAction;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.ImageInfo;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.OtpInfo;
import in.swiggy.android.tejas.feature.timeline.model.PaymentInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import in.swiggy.android.tejas.feature.timeline.model.header.HeaderInfo;
import in.swiggy.android.tejas.feature.timeline.model.header.HeaderInstruction;
import in.swiggy.android.tejas.feature.timeline.model.header.TimelineHeaderInfo;
import in.swiggy.android.tejas.feature.timeline.model.header.TrackingHeaderInfo;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.flowable.b0;
import io.reactivex.internal.operators.flowable.e0;
import io.reactivex.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends in.swiggy.android.dash.timeline.c {
    public dagger.b A;
    public boolean A0;
    public dagger.b B;
    public final k B0;
    public dagger.b C;
    public final MutableLiveData C0;
    public dagger.b D;
    public final MutableLiveData D0;
    public dagger.b E;
    public final in.swiggy.android.analytics.interfaces.a E0;
    public final ObservableArrayList F;
    public boolean F0;
    public final List G;
    public final m G0;
    public final TrackingService H;
    public final in.swiggy.android.dash.tracking.header.b H0;
    public final in.swiggy.android.tejas.feature.tracking.cards.a I;
    public final in.swiggy.android.dash.tracking.header.a I0;
    public final in.swiggy.android.dash.tracking.cards.a J;
    public final j J0;
    public final in.swiggy.android.dash.tracking.status.a K;
    public final in.swiggy.android.repositories.nps.service.a L;
    public final in.swiggy.android.commons.utils.gson.c M;
    public final in.swiggy.android.commons.utils.contextservice.c N;
    public final io.reactivex.processors.c O;
    public TimelineResponseData P;
    public final TimelineResponseData Q;
    public final MapViewModel R;
    public final in.swiggy.android.tejas.feature.tracking.b S;
    public final ObservableInt T;
    public in.swiggy.android.dash.timeline.list.viewModel.b U;
    public boolean V;
    public final ObservableInt W;
    public int X;
    public int Y;
    public final ObservableInt Z;
    public final ObservableField a0;
    public final ObservableField b0;
    public final ObservableField c0;
    public final int d0;
    public final int e0;
    public ConsumerSingleObserver f0;
    public io.reactivex.disposables.b g0;
    public final int h0;
    public boolean i0;
    public final ObservableBoolean j0;
    public final ObservableBoolean k0;
    public final ObservableField l0;
    public final ObservableField m0;
    public final ObservableField n0;
    public boolean o0;
    public Function0 p0;
    public boolean q0;
    public BulletTextDialogueData r0;
    public Destination s0;
    public Destination t0;
    public boolean u0;
    public boolean v0;
    public boolean w0;
    public String x0;
    public String y0;
    public in.swiggy.android.analytics.newrelic.b z;
    public long z0;

    public n(TimelineResponseData timelineResponseData, String str, String str2, String str3, in.swiggy.android.tejas.feature.orderdetails.a aVar, TrackingService trackingService, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.tejas.feature.tracking.cards.a aVar2, in.swiggy.android.dash.tracking.cards.a aVar3, in.swiggy.android.dash.tracking.status.a aVar4, MapViewModel mapViewModel, in.swiggy.android.tejas.feature.tracking.b bVar, in.swiggy.android.tejas.feature.timeline.b bVar2, in.swiggy.android.repositories.nps.service.a aVar5, in.swiggy.android.commons.utils.gson.c cVar, in.swiggy.android.commons.utils.contextservice.c cVar2, io.reactivex.disposables.a aVar6, in.swiggy.android.analytics.interfaces.a aVar7, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar8, in.swiggy.android.tejas.network.providers.d dVar2) {
        super(str3, str, str2, aVar, kVar, dVar, aVar6, bVar2, sharedPreferences, aVar8, dVar2, aVar7);
        this.F = new ObservableArrayList();
        this.G = a0.j(new in.swiggy.android.dash.tracking.cards.viewmodels.b(), new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)), new in.swiggy.android.dash.tracking.cards.viewmodels.b(), new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
        this.O = new io.reactivex.processors.c();
        this.T = new ObservableInt(8);
        this.W = new ObservableInt(-1);
        this.X = -1;
        this.Y = -1;
        this.Z = new ObservableInt();
        this.a0 = new ObservableField();
        this.b0 = new ObservableField();
        this.c0 = new ObservableField(8);
        int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_280dp);
        this.d0 = iN;
        this.e0 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp) + iN;
        this.h0 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_100dp) + kVar.n(in.swiggy.android.commonsui.ui.g.dimen_30dp) + kVar.n(in.swiggy.android.commonsui.ui.g.dimen_60dp) + kVar.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_52dp);
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        kVar.n(in.swiggy.android.dash.f.font_size_20sp);
        this.j0 = new ObservableBoolean(false);
        this.k0 = new ObservableBoolean(false);
        this.l0 = new ObservableField();
        this.m0 = new ObservableField();
        this.n0 = new ObservableField();
        this.p0 = new in.swiggy.android.dash.timeline.list.viewModel.f(16);
        this.B0 = new k(this, 0);
        MutableLiveData mutableLiveData = new MutableLiveData("");
        this.C0 = mutableLiveData;
        this.D0 = mutableLiveData;
        this.G0 = new m(this, 0);
        this.I0 = new in.swiggy.android.dash.tracking.header.a(aVar7, kVar);
        this.J0 = new j(this, 1);
        this.H = trackingService;
        this.I = aVar2;
        this.J = aVar3;
        this.K = aVar4;
        this.R = mapViewModel;
        this.S = bVar;
        this.L = aVar5;
        this.M = cVar;
        this.N = cVar2;
        this.E0 = aVar7;
        this.P = timelineResponseData;
        this.Q = timelineResponseData;
        this.H0 = new in.swiggy.android.dash.tracking.header.b(timelineResponseData, dVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:122:0x030d  */
    /* JADX WARN: Code duplicated, block: B:140:0x034f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0360  */
    /* JADX WARN: Code duplicated, block: B:145:0x0366  */
    /* JADX WARN: Code duplicated, block: B:155:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:159:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:162:0x03fb A[LOOP:1: B:157:0x03ea->B:162:0x03fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:166:0x0405  */
    /* JADX WARN: Code duplicated, block: B:168:0x040b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0410 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x042b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0453  */
    /* JADX WARN: Code duplicated, block: B:178:0x0460  */
    /* JADX WARN: Code duplicated, block: B:181:0x046b A[LOOP:4: B:176:0x045a->B:181:0x046b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x0476  */
    /* JADX WARN: Code duplicated, block: B:186:0x047b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0481  */
    /* JADX WARN: Code duplicated, block: B:190:0x0486  */
    /* JADX WARN: Code duplicated, block: B:193:0x048e  */
    /* JADX WARN: Code duplicated, block: B:195:0x04df  */
    /* JADX WARN: Code duplicated, block: B:198:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:201:0x0504  */
    /* JADX WARN: Code duplicated, block: B:202:0x0507  */
    /* JADX WARN: Code duplicated, block: B:204:0x0564  */
    /* JADX WARN: Code duplicated, block: B:207:0x0575  */
    /* JADX WARN: Code duplicated, block: B:209:0x057e  */
    /* JADX WARN: Code duplicated, block: B:210:0x058d  */
    /* JADX WARN: Code duplicated, block: B:213:0x0592  */
    /* JADX WARN: Code duplicated, block: B:215:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:268:0x0675  */
    /* JADX WARN: Code duplicated, block: B:271:0x0686  */
    /* JADX WARN: Code duplicated, block: B:274:0x0692 A[LOOP:3: B:269:0x0680->B:274:0x0692, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:277:0x0699  */
    /* JADX WARN: Code duplicated, block: B:280:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:283:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:323:0x026a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x05b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x03ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x03fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x0690 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x0695 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x046e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x046f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ea A[PHI: r1 r4 r23 r24 r28 r29 r30 r31
  0x01ea: PHI (r1v31 boolean) = (r1v26 boolean), (r1v52 boolean), (r1v29 boolean), (r1v32 boolean) binds: [B:102:0x02d0, B:86:0x023f, B:78:0x020b, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x01ea: PHI (r4v23 in.swiggy.android.tejas.feature.timeline.model.OrderInfo) = 
  (r4v14 in.swiggy.android.tejas.feature.timeline.model.OrderInfo)
  (r4v18 in.swiggy.android.tejas.feature.timeline.model.OrderInfo)
  (r4v19 in.swiggy.android.tejas.feature.timeline.model.OrderInfo)
  (r4v24 in.swiggy.android.tejas.feature.timeline.model.OrderInfo)
 binds: [B:102:0x02d0, B:86:0x023f, B:78:0x020b, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x01ea: PHI (r23v5 int) = (r23v0 int), (r23v2 int), (r23v3 int), (r23v6 int) binds: [B:102:0x02d0, B:86:0x023f, B:78:0x020b, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x01ea: PHI (r24v10 android.content.SharedPreferences) = 
  (r24v5 android.content.SharedPreferences)
  (r24v7 android.content.SharedPreferences)
  (r24v8 android.content.SharedPreferences)
  (r24v11 android.content.SharedPreferences)
 binds: [B:102:0x02d0, B:86:0x023f, B:78:0x020b, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x01ea: PHI (r28v12 in.swiggy.android.dash.tracking.map.MapViewModel) = 
  (r28v7 in.swiggy.android.dash.tracking.map.MapViewModel)
  (r28v9 in.swiggy.android.dash.tracking.map.MapViewModel)
  (r28v10 in.swiggy.android.dash.tracking.map.MapViewModel)
  (r28v13 in.swiggy.android.dash.tracking.map.MapViewModel)
 binds: [B:102:0x02d0, B:86:0x023f, B:78:0x020b, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x01ea: PHI (r29v12 androidx.databinding.ObservableInt) = 
  (r29v7 androidx.databinding.ObservableInt)
  (r29v9 androidx.databinding.ObservableInt)
  (r29v10 androidx.databinding.ObservableInt)
  (r29v13 androidx.databinding.ObservableInt)
 binds: [B:102:0x02d0, B:86:0x023f, B:78:0x020b, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x01ea: PHI (r30v14 java.lang.Object) = (r30v9 java.lang.Object), (r30v11 java.lang.Object), (r30v12 java.lang.Object), (r30v15 java.lang.Object) binds: [B:102:0x02d0, B:86:0x023f, B:78:0x020b, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x01ea: PHI (r31v10 in.swiggy.android.mvvm.services.k) = 
  (r31v5 in.swiggy.android.mvvm.services.k)
  (r31v7 in.swiggy.android.mvvm.services.k)
  (r31v8 in.swiggy.android.mvvm.services.k)
  (r31v11 in.swiggy.android.mvvm.services.k)
 binds: [B:102:0x02d0, B:86:0x023f, B:78:0x020b, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0242 A[PHI: r1 r4 r23 r24 r28 r29 r30 r31
  0x0242: PHI (r1v30 boolean) = (r1v28 boolean), (r1v54 boolean) binds: [B:86:0x023f, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x0242: PHI (r4v20 in.swiggy.android.tejas.feature.timeline.model.OrderInfo) = 
  (r4v18 in.swiggy.android.tejas.feature.timeline.model.OrderInfo)
  (r4v24 in.swiggy.android.tejas.feature.timeline.model.OrderInfo)
 binds: [B:86:0x023f, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x0242: PHI (r23v4 int) = (r23v2 int), (r23v6 int) binds: [B:86:0x023f, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x0242: PHI (r24v9 android.content.SharedPreferences) = (r24v7 android.content.SharedPreferences), (r24v11 android.content.SharedPreferences) binds: [B:86:0x023f, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x0242: PHI (r28v11 in.swiggy.android.dash.tracking.map.MapViewModel) = (r28v9 in.swiggy.android.dash.tracking.map.MapViewModel), (r28v13 in.swiggy.android.dash.tracking.map.MapViewModel) binds: [B:86:0x023f, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x0242: PHI (r29v11 androidx.databinding.ObservableInt) = (r29v9 androidx.databinding.ObservableInt), (r29v13 androidx.databinding.ObservableInt) binds: [B:86:0x023f, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x0242: PHI (r30v13 java.lang.Object) = (r30v11 java.lang.Object), (r30v15 java.lang.Object) binds: [B:86:0x023f, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x0242: PHI (r31v9 in.swiggy.android.mvvm.services.k) = (r31v7 in.swiggy.android.mvvm.services.k), (r31v11 in.swiggy.android.mvvm.services.k) binds: [B:86:0x023f, B:75:0x01e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x025e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.databinding.ObservableArrayList, java.util.AbstractList, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r2v18, types: [androidx.databinding.ObservableInt] */
    /* JADX WARN: Type inference failed for: r2v20, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r2v21, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r2v27, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r9v10, types: [int] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [int] */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v9 */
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
    @Override // in.swiggy.android.dash.timeline.c
    public final void d(TimelineResponseData timelineResponseData) {
        TimelineState timelineState;
        MetaInfo meta;
        PaymentInfo paymentInfo;
        Object obj;
        MapViewModel mapViewModel;
        in.swiggy.android.mvvm.services.k kVar;
        ?? r1;
        String id;
        Iterator it;
        ?? r9;
        int i2;
        MapViewModel mapViewModel2;
        in.swiggy.android.dash.tracking.map.h hVar;
        com.google.android.gms.maps.model.g gVar;
        com.google.android.gms.maps.model.e eVar;
        MetaInfo meta2;
        ImageInfo imageInfo;
        ?? images;
        Image image;
        SharedPreferences sharedPreferences;
        boolean z;
        String shareableUrl;
        TrackingService trackingService;
        int i3;
        boolean z2;
        boolean z3;
        SharedPreferences sharedPreferences2;
        in.swiggy.android.dash.timeline.list.viewModel.b yVar;
        ?? r5;
        int i4;
        int i5;
        boolean z4;
        Iterator it2;
        int i6;
        MetaInfo meta3;
        OtpInfo otpInfo;
        Iterator it3;
        int i7;
        String orderType;
        String status;
        Destination destination;
        LatLng latLngC;
        String string;
        String str;
        DashLocation location;
        boolean z5;
        boolean z6;
        in.swiggy.android.dash.timeline.list.viewModel.k kVar2;
        dagger.b bVar;
        int i8;
        boolean z7;
        Function0 fVar;
        boolean z8;
        in.swiggy.android.dash.timeline.list.viewModel.b jVar;
        boolean z9;
        in.swiggy.android.dash.timeline.list.viewModel.j jVar2;
        dagger.b bVar2;
        PaymentInfo paymentInfo2;
        boolean z10;
        PaymentInfo paymentInfo3;
        TimelineState timelineState2;
        timelineResponseData.getClass();
        this.P = timelineResponseData;
        OrderInfo orderInfo = timelineResponseData.getOrderInfo();
        this.H0.a(timelineResponseData);
        List<TimelineState> timelineState3 = timelineResponseData.getTimelineState();
        String str2 = "-";
        in.swiggy.android.analytics.interfaces.a aVar = this.y;
        if (timelineState3 != null) {
            for (TimelineState timelineState4 : timelineState3) {
                if (!this.o0) {
                    this.o0 = true;
                    aVar.p(aVar.t(in.swiggy.android.dash.timeline.c.c(orderInfo != null ? orderInfo.getOrderType() : null), "-", this.n, 9999));
                }
                boolean zE = Intrinsics.e(timelineState4.getStatus(), "ACTIVE");
                MapViewModel mapViewModel3 = this.R;
                ObservableInt observableInt = this.Z;
                in.swiggy.android.mvvm.services.k kVar3 = this.f40958m;
                ?? r13 = this.F;
                if (zE) {
                    in.swiggy.android.dash.timeline.list.viewModel.b bVar3 = this.U;
                    SharedPreferences sharedPreferences3 = this.u;
                    ObservableField observableField = this.n0;
                    ObservableField observableField2 = this.m0;
                    ObservableField observableField3 = this.l0;
                    if (bVar3 != null) {
                        TimelineState timelineState5 = bVar3.x;
                        obj = "ACTIVE";
                        if (Intrinsics.e(timelineState5 != null ? timelineState5.getId() : null, timelineState4.getId())) {
                            in.swiggy.android.dash.timeline.list.viewModel.b bVar4 = this.U;
                            if (Intrinsics.e((bVar4 == null || (timelineState2 = bVar4.x) == null) ? null : timelineState2.getId(), timelineState4.getId())) {
                                MetaInfo meta4 = timelineState4.getMeta();
                                in.swiggy.android.dash.a aVarK = in.swiggy.android.widget.instamart.grid.di.a.k((meta4 == null || (paymentInfo3 = meta4.getPaymentInfo()) == null) ? null : paymentInfo3.getOverlayCta(), kVar3);
                                if (aVarK != null) {
                                    observableField3.f(aVarK.f40717a);
                                    observableField2.f(Integer.valueOf(aVarK.b));
                                    observableField.f(Integer.valueOf(aVarK.f40718c));
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                this.i0 = z10;
                                in.swiggy.android.dash.timeline.list.viewModel.b bVar5 = this.U;
                                if (bVar5 != null) {
                                    bVar5.x = timelineState4;
                                    bVar5.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                                    bVar5.A.f(0);
                                    z = false;
                                    sharedPreferences = sharedPreferences3;
                                    orderInfo = orderInfo;
                                    mapViewModel = mapViewModel3;
                                    observableInt = observableInt;
                                    kVar = kVar3;
                                    obj = obj;
                                } else {
                                    sharedPreferences = sharedPreferences3;
                                    orderInfo = orderInfo;
                                    mapViewModel = mapViewModel3;
                                    observableInt = observableInt;
                                    kVar = kVar3;
                                    obj = obj;
                                    z = false;
                                }
                            } else {
                                sharedPreferences = sharedPreferences3;
                                orderInfo = orderInfo;
                                mapViewModel = mapViewModel3;
                                observableInt = observableInt;
                                kVar = kVar3;
                                obj = obj;
                                z = false;
                            }
                        }
                        h(this.x0, this.n);
                        shareableUrl = timelineResponseData.getShareableUrl();
                        trackingService = this.H;
                        if (shareableUrl != null) {
                            i3 = sharedPreferences.getInt("help.tooltip.shown.count", z ? 1 : 0);
                            if (i3 < 1) {
                                sharedPreferences.edit().putInt("help.tooltip.shown.count", i3 + 1).apply();
                                z2 = true;
                            } else {
                                z2 = z ? 1 : 0;
                            }
                            if (!this.q0) {
                                trackingService.a(z2, true);
                                this.q0 = true;
                            }
                            this.p0 = new i(2, this, shareableUrl);
                        } else {
                            trackingService.a(z, z);
                            this.p0 = new in.swiggy.android.dash.timeline.list.viewModel.f(17);
                        }
                        this.r0 = timelineResponseData.getHelpBulletText();
                        r1 = z;
                    } else {
                        obj = "ACTIVE";
                    }
                    this.s0 = o.z(timelineState4, 0);
                    this.t0 = o.z(timelineState4, 1);
                    MetaInfo meta5 = timelineState4.getMeta();
                    in.swiggy.android.dash.a aVarK2 = in.swiggy.android.widget.instamart.grid.di.a.k((meta5 == null || (paymentInfo2 = meta5.getPaymentInfo()) == null) ? null : paymentInfo2.getOverlayCta(), kVar3);
                    if (aVarK2 != null) {
                        observableField3.f(aVarK2.f40717a);
                        observableField2.f(Integer.valueOf(aVarK2.b));
                        observableField.f(Integer.valueOf(aVarK2.f40718c));
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.i0 = z3;
                    int i9 = this.h0;
                    observableInt.f(i9);
                    mapViewModel3.n = i9;
                    HeaderInfo headerInfo = timelineResponseData.getHeaderInfo();
                    String type = timelineState4.getType();
                    if (type != null) {
                        int iHashCode = type.hashCode();
                        String str3 = this.o;
                        switch (iHashCode) {
                            case -1453420920:
                                orderInfo = orderInfo;
                                observableInt = observableInt;
                                kVar3 = kVar3;
                                obj = obj;
                                mapViewModel = mapViewModel3;
                                i8 = 28;
                                sharedPreferences2 = sharedPreferences3;
                                z7 = false;
                                z4 = false;
                                if (type.equals("terminal_view")) {
                                    MetaInfo meta6 = timelineState4.getMeta();
                                    List actionList = meta6 != null ? meta6.getActionList() : null;
                                    int size = actionList != null ? actionList.size() : 0;
                                    Function0[] function0Arr = new Function0[size];
                                    for (int i10 = 0; i10 < size; i10++) {
                                        DashAction dashAction = actionList != null ? (DashAction) actionList.get(i10) : null;
                                        String type2 = dashAction != null ? dashAction.getType() : null;
                                        if (type2 != null) {
                                            switch (type2.hashCode()) {
                                                case -856564163:
                                                    if (type2.equals(DashAction.ACTION_TYPE_DELIVERED_CLOSE)) {
                                                        fVar = new k(this, 4);
                                                    } else {
                                                        fVar = new in.swiggy.android.dash.timeline.list.viewModel.f(18);
                                                    }
                                                    break;
                                                case -473545785:
                                                    if (type2.equals(DashAction.ACTION_CALL_PARTNER)) {
                                                        fVar = new i(3, timelineState4, this);
                                                    } else {
                                                        fVar = new in.swiggy.android.dash.timeline.list.viewModel.f(18);
                                                    }
                                                    break;
                                                case -340584118:
                                                    if (type2.equals(DashAction.ACTION_TYPE_CANCELLED_CLOSE)) {
                                                        fVar = new k(this, 4);
                                                    } else {
                                                        fVar = new in.swiggy.android.dash.timeline.list.viewModel.f(18);
                                                    }
                                                    break;
                                                case 632296920:
                                                    if (type2.equals(DashAction.ACTION_NOT_DELIVERED_CALL)) {
                                                        fVar = new i(3, timelineState4, this);
                                                    } else {
                                                        fVar = new in.swiggy.android.dash.timeline.list.viewModel.f(18);
                                                    }
                                                    break;
                                                case 1037001342:
                                                    if (type2.equals(DashAction.ACTION_TYPE_VIEW_RECEIPT)) {
                                                        fVar = new k(this, 5);
                                                    } else {
                                                        fVar = new in.swiggy.android.dash.timeline.list.viewModel.f(18);
                                                    }
                                                    break;
                                                case 2108223966:
                                                    if (type2.equals(DashAction.ACTION_TYPE_GOT_IT_CLOSE)) {
                                                        fVar = new k(this, 4);
                                                    }
                                                    fVar = new in.swiggy.android.dash.timeline.list.viewModel.f(18);
                                                    break;
                                                default:
                                                    fVar = new in.swiggy.android.dash.timeline.list.viewModel.f(18);
                                                    break;
                                            }
                                        } else {
                                            fVar = new in.swiggy.android.dash.timeline.list.viewModel.f(18);
                                        }
                                        function0Arr[i10] = fVar;
                                    }
                                    r5 = 1;
                                    i4 = 28;
                                    i5 = 9;
                                    yVar = new y(timelineState4, (Function0) x.C(0, function0Arr), (Function0) x.C(1, function0Arr), new k(this, 3), new j(this, 7));
                                    timelineState4 = timelineState4;
                                    dagger.b bVar6 = this.C;
                                    if (bVar6 == null) {
                                        Intrinsics.l("terminalTimelineStateViewModelInjector");
                                        throw null;
                                    }
                                    bVar6.injectMembers(yVar);
                                } else {
                                    i4 = i8;
                                    i5 = 9;
                                    z5 = true;
                                    z6 = z7;
                                    kVar2 = new in.swiggy.android.dash.timeline.list.viewModel.k(timelineState4, new j(this, i5));
                                    bVar = this.B;
                                    if (bVar != null) {
                                        Intrinsics.l("generalTimelineStateViewModelInjector");
                                        throw null;
                                    }
                                    bVar.injectMembers(kVar2);
                                    yVar = kVar2;
                                    z4 = z6;
                                    r5 = z5;
                                }
                                yVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(i4));
                                yVar.f40986j.f(8);
                                yVar.A.f(z4 ? 1 : 0);
                                this.U = yVar;
                                it2 = r13.iterator();
                                i6 = z4 ? 1 : 0;
                                while (true) {
                                    if (!it2.hasNext()) {
                                        i6 = -1;
                                    } else if (!(((in.swiggy.android.dash.c) it2.next()) instanceof u)) {
                                        i6++;
                                    }
                                }
                                meta3 = timelineState4.getMeta();
                                if (meta3 != null) {
                                    otpInfo = meta3.getOtpInfo();
                                } else {
                                    otpInfo = null;
                                }
                                if (i6 == -1 && otpInfo != null) {
                                    u uVar = new u(otpInfo.getMessage(), otpInfo.getOtp());
                                    uVar.f40927c.f(z4 ? 1 : 0);
                                    r13.add(uVar);
                                }
                                if (this.V) {
                                    kVar = kVar3;
                                    it3 = r13.iterator();
                                    i7 = z4 ? 1 : 0;
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            i7 = -1;
                                        } else if (!(((in.swiggy.android.dash.c) it3.next()) instanceof in.swiggy.android.dash.timeline.list.viewModel.b)) {
                                            i7++;
                                        }
                                    }
                                    r13.set(i7, this.U);
                                } else {
                                    this.V = r5;
                                    kVar = kVar3;
                                    r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.f.white100));
                                    r13.add(this.U);
                                    r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                                }
                                if (orderInfo != null) {
                                    orderType = orderInfo.getOrderType();
                                } else {
                                    orderType = null;
                                }
                                this.x0 = orderType;
                                if (orderInfo != null) {
                                    status = orderInfo.getStatus();
                                } else {
                                    status = null;
                                }
                                this.y0 = status;
                                if (this.v0) {
                                    sharedPreferences = sharedPreferences2;
                                    z = z4;
                                } else {
                                    this.v0 = r5;
                                    this.w0 = r5;
                                    p();
                                    r13.addAll(this.G);
                                    io.reactivex.processors.c cVar = this.O;
                                    cVar.getClass();
                                    b0 b0VarJ = new e0(cVar, r5).j();
                                    s sVar = io.reactivex.schedulers.f.f86927c;
                                    io.reactivex.disposables.b bVarL = b0VarJ.p(sVar).i(sVar).l(new e(new j(this, 12), 13), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(12), 15));
                                    io.reactivex.disposables.a aVar2 = this.q;
                                    aVar2.b(bVarL);
                                    String str4 = this.n;
                                    destination = this.t0;
                                    if (destination != null || (location = destination.getLocation()) == null) {
                                        latLngC = null;
                                    } else {
                                        latLngC = location.c();
                                    }
                                    boolean zB = in.swiggy.android.widget.rxcards.viewmodels.rig.o.B(sharedPreferences2);
                                    boolean zA = this.L.a();
                                    sharedPreferences = sharedPreferences2;
                                    string = sharedPreferences.getString("swiggy_stringsVersion", "0");
                                    if (string == null) {
                                        str = "";
                                    } else {
                                        str = string;
                                    }
                                    io.reactivex.internal.operators.single.d dVar = new io.reactivex.internal.operators.single.d(this.I.b(new CardRequest(str4, latLngC, zB, zA, str, (Map<String, CardRequestMetadata>) this.M.b(sharedPreferences.getString("track_card_shown_ids", null), new TrackingViewModel$loadTrackCards$1().getType()), "DASH")).e(sVar), io.reactivex.android.schedulers.b.a(), z4 ? 1 : 0);
                                    ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new e(new j(this, 10), 10), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(i5), 13));
                                    dVar.c(consumerSingleObserver);
                                    aVar2.b(consumerSingleObserver);
                                    z = z4;
                                }
                                h(this.x0, this.n);
                                shareableUrl = timelineResponseData.getShareableUrl();
                                trackingService = this.H;
                                if (shareableUrl != null) {
                                    i3 = sharedPreferences.getInt("help.tooltip.shown.count", z ? 1 : 0);
                                    if (i3 < 1) {
                                        sharedPreferences.edit().putInt("help.tooltip.shown.count", i3 + 1).apply();
                                        z2 = true;
                                    } else {
                                        z2 = z ? 1 : 0;
                                    }
                                    if (!this.q0) {
                                        trackingService.a(z2, true);
                                        this.q0 = true;
                                    }
                                    this.p0 = new i(2, this, shareableUrl);
                                } else {
                                    trackingService.a(z, z);
                                    this.p0 = new in.swiggy.android.dash.timeline.list.viewModel.f(17);
                                }
                                this.r0 = timelineResponseData.getHelpBulletText();
                                r1 = z;
                                break;
                            case 148659551:
                                orderInfo = orderInfo;
                                observableInt = observableInt;
                                kVar3 = kVar3;
                                obj = obj;
                                mapViewModel = mapViewModel3;
                                i8 = 28;
                                sharedPreferences2 = sharedPreferences3;
                                z8 = false;
                                z6 = false;
                                if (!type.equals("CONFIRM_CART")) {
                                    i4 = 28;
                                    i5 = 9;
                                    z5 = true;
                                    kVar2 = new in.swiggy.android.dash.timeline.list.viewModel.k(timelineState4, new j(this, i5));
                                    bVar = this.B;
                                    if (bVar != null) {
                                        Intrinsics.l("generalTimelineStateViewModelInjector");
                                        throw null;
                                    }
                                    bVar.injectMembers(kVar2);
                                    yVar = kVar2;
                                    z4 = z6;
                                    r5 = z5;
                                    yVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(i4));
                                    yVar.f40986j.f(8);
                                    yVar.A.f(z4 ? 1 : 0);
                                    this.U = yVar;
                                    it2 = r13.iterator();
                                    i6 = z4 ? 1 : 0;
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            i6 = -1;
                                        } else if (!(((in.swiggy.android.dash.c) it2.next()) instanceof u)) {
                                            i6++;
                                        }
                                    }
                                    meta3 = timelineState4.getMeta();
                                    if (meta3 != null) {
                                        otpInfo = meta3.getOtpInfo();
                                    } else {
                                        otpInfo = null;
                                    }
                                    if (i6 == -1) {
                                        u uVar2 = new u(otpInfo.getMessage(), otpInfo.getOtp());
                                        uVar2.f40927c.f(z4 ? 1 : 0);
                                        r13.add(uVar2);
                                    }
                                    if (this.V) {
                                        this.V = r5;
                                        kVar = kVar3;
                                        r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.f.white100));
                                        r13.add(this.U);
                                        r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                                    } else {
                                        kVar = kVar3;
                                        it3 = r13.iterator();
                                        i7 = z4 ? 1 : 0;
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                i7 = -1;
                                            } else if (!(((in.swiggy.android.dash.c) it3.next()) instanceof in.swiggy.android.dash.timeline.list.viewModel.b)) {
                                                i7++;
                                            }
                                        }
                                        r13.set(i7, this.U);
                                    }
                                    if (orderInfo != null) {
                                        orderType = orderInfo.getOrderType();
                                    } else {
                                        orderType = null;
                                    }
                                    this.x0 = orderType;
                                    if (orderInfo != null) {
                                        status = orderInfo.getStatus();
                                    } else {
                                        status = null;
                                    }
                                    this.y0 = status;
                                    if (this.v0) {
                                        this.v0 = r5;
                                        this.w0 = r5;
                                        p();
                                        r13.addAll(this.G);
                                        io.reactivex.processors.c cVar2 = this.O;
                                        cVar2.getClass();
                                        b0 b0VarJ2 = new e0(cVar2, r5).j();
                                        s sVar2 = io.reactivex.schedulers.f.f86927c;
                                        io.reactivex.disposables.b bVarL2 = b0VarJ2.p(sVar2).i(sVar2).l(new e(new j(this, 12), 13), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(12), 15));
                                        io.reactivex.disposables.a aVar3 = this.q;
                                        aVar3.b(bVarL2);
                                        String str5 = this.n;
                                        destination = this.t0;
                                        if (destination != null) {
                                            latLngC = null;
                                        } else {
                                            latLngC = null;
                                        }
                                        boolean zB2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.B(sharedPreferences2);
                                        boolean zA2 = this.L.a();
                                        sharedPreferences = sharedPreferences2;
                                        string = sharedPreferences.getString("swiggy_stringsVersion", "0");
                                        if (string == null) {
                                            str = "";
                                        } else {
                                            str = string;
                                        }
                                        io.reactivex.internal.operators.single.d dVar2 = new io.reactivex.internal.operators.single.d(this.I.b(new CardRequest(str5, latLngC, zB2, zA2, str, (Map<String, CardRequestMetadata>) this.M.b(sharedPreferences.getString("track_card_shown_ids", null), new TrackingViewModel$loadTrackCards$1().getType()), "DASH")).e(sVar2), io.reactivex.android.schedulers.b.a(), z4 ? 1 : 0);
                                        ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new e(new j(this, 10), 10), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(i5), 13));
                                        dVar2.c(consumerSingleObserver2);
                                        aVar3.b(consumerSingleObserver2);
                                        z = z4;
                                    } else {
                                        sharedPreferences = sharedPreferences2;
                                        z = z4;
                                    }
                                    h(this.x0, this.n);
                                    shareableUrl = timelineResponseData.getShareableUrl();
                                    trackingService = this.H;
                                    if (shareableUrl != null) {
                                        i3 = sharedPreferences.getInt("help.tooltip.shown.count", z ? 1 : 0);
                                        if (i3 < 1) {
                                            sharedPreferences.edit().putInt("help.tooltip.shown.count", i3 + 1).apply();
                                            z2 = true;
                                        } else {
                                            z2 = z ? 1 : 0;
                                        }
                                        if (!this.q0) {
                                            trackingService.a(z2, true);
                                            this.q0 = true;
                                        }
                                        this.p0 = new i(2, this, shareableUrl);
                                    } else {
                                        trackingService.a(z, z);
                                        this.p0 = new in.swiggy.android.dash.timeline.list.viewModel.f(17);
                                    }
                                    this.r0 = timelineResponseData.getHelpBulletText();
                                    r1 = z;
                                } else {
                                    jVar = new in.swiggy.android.dash.timeline.list.viewModel.j(timelineState4, this.n, 400003, orderInfo, str3, new j(this, 4), new j(this, 5));
                                    orderInfo = orderInfo;
                                    dagger.b bVar7 = this.A;
                                    if (bVar7 == null) {
                                        Intrinsics.l("confirmCartTimelineStateViewModelInjector");
                                        throw null;
                                    }
                                    bVar7.injectMembers(jVar);
                                    yVar = jVar;
                                    timelineState4 = timelineState4;
                                    i4 = i8;
                                    i5 = 9;
                                    r5 = 1;
                                    z4 = z8;
                                    yVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(i4));
                                    yVar.f40986j.f(8);
                                    yVar.A.f(z4 ? 1 : 0);
                                    this.U = yVar;
                                    it2 = r13.iterator();
                                    i6 = z4 ? 1 : 0;
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            i6 = -1;
                                        } else if (!(((in.swiggy.android.dash.c) it2.next()) instanceof u)) {
                                            i6++;
                                        }
                                    }
                                    meta3 = timelineState4.getMeta();
                                    if (meta3 != null) {
                                        otpInfo = meta3.getOtpInfo();
                                    } else {
                                        otpInfo = null;
                                    }
                                    if (i6 == -1) {
                                        u uVar3 = new u(otpInfo.getMessage(), otpInfo.getOtp());
                                        uVar3.f40927c.f(z4 ? 1 : 0);
                                        r13.add(uVar3);
                                    }
                                    if (this.V) {
                                        this.V = r5;
                                        kVar = kVar3;
                                        r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.f.white100));
                                        r13.add(this.U);
                                        r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                                    } else {
                                        kVar = kVar3;
                                        it3 = r13.iterator();
                                        i7 = z4 ? 1 : 0;
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                i7 = -1;
                                            } else if (!(((in.swiggy.android.dash.c) it3.next()) instanceof in.swiggy.android.dash.timeline.list.viewModel.b)) {
                                                i7++;
                                            }
                                        }
                                        r13.set(i7, this.U);
                                    }
                                    if (orderInfo != null) {
                                        orderType = orderInfo.getOrderType();
                                    } else {
                                        orderType = null;
                                    }
                                    this.x0 = orderType;
                                    if (orderInfo != null) {
                                        status = orderInfo.getStatus();
                                    } else {
                                        status = null;
                                    }
                                    this.y0 = status;
                                    if (this.v0) {
                                        this.v0 = r5;
                                        this.w0 = r5;
                                        p();
                                        r13.addAll(this.G);
                                        io.reactivex.processors.c cVar3 = this.O;
                                        cVar3.getClass();
                                        b0 b0VarJ3 = new e0(cVar3, r5).j();
                                        s sVar3 = io.reactivex.schedulers.f.f86927c;
                                        io.reactivex.disposables.b bVarL3 = b0VarJ3.p(sVar3).i(sVar3).l(new e(new j(this, 12), 13), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(12), 15));
                                        io.reactivex.disposables.a aVar4 = this.q;
                                        aVar4.b(bVarL3);
                                        String str6 = this.n;
                                        destination = this.t0;
                                        if (destination != null) {
                                            latLngC = null;
                                        } else {
                                            latLngC = null;
                                        }
                                        boolean zB3 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.B(sharedPreferences2);
                                        boolean zA3 = this.L.a();
                                        sharedPreferences = sharedPreferences2;
                                        string = sharedPreferences.getString("swiggy_stringsVersion", "0");
                                        if (string == null) {
                                            str = "";
                                        } else {
                                            str = string;
                                        }
                                        io.reactivex.internal.operators.single.d dVar3 = new io.reactivex.internal.operators.single.d(this.I.b(new CardRequest(str6, latLngC, zB3, zA3, str, (Map<String, CardRequestMetadata>) this.M.b(sharedPreferences.getString("track_card_shown_ids", null), new TrackingViewModel$loadTrackCards$1().getType()), "DASH")).e(sVar3), io.reactivex.android.schedulers.b.a(), z4 ? 1 : 0);
                                        ConsumerSingleObserver consumerSingleObserver3 = new ConsumerSingleObserver(new e(new j(this, 10), 10), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(i5), 13));
                                        dVar3.c(consumerSingleObserver3);
                                        aVar4.b(consumerSingleObserver3);
                                        z = z4;
                                    } else {
                                        sharedPreferences = sharedPreferences2;
                                        z = z4;
                                    }
                                    h(this.x0, this.n);
                                    shareableUrl = timelineResponseData.getShareableUrl();
                                    trackingService = this.H;
                                    if (shareableUrl != null) {
                                        i3 = sharedPreferences.getInt("help.tooltip.shown.count", z ? 1 : 0);
                                        if (i3 < 1) {
                                            sharedPreferences.edit().putInt("help.tooltip.shown.count", i3 + 1).apply();
                                            z2 = true;
                                        } else {
                                            z2 = z ? 1 : 0;
                                        }
                                        if (!this.q0) {
                                            trackingService.a(z2, true);
                                            this.q0 = true;
                                        }
                                        this.p0 = new i(2, this, shareableUrl);
                                    } else {
                                        trackingService.a(z, z);
                                        this.p0 = new in.swiggy.android.dash.timeline.list.viewModel.f(17);
                                    }
                                    this.r0 = timelineResponseData.getHelpBulletText();
                                    r1 = z;
                                }
                                break;
                            case 340212701:
                                orderInfo = orderInfo;
                                observableInt = observableInt;
                                kVar3 = kVar3;
                                obj = obj;
                                mapViewModel = mapViewModel3;
                                i8 = 28;
                                sharedPreferences2 = sharedPreferences3;
                                z9 = false;
                                z7 = false;
                                if (type.equals("BILL_VIEW")) {
                                    OrderInfo orderInfo2 = orderInfo;
                                    jVar2 = new in.swiggy.android.dash.timeline.list.viewModel.j(timelineState4, this.n, 400002, orderInfo2, str3, new j(this, 2), new j(this, 3));
                                    orderInfo = orderInfo2;
                                    bVar2 = this.A;
                                    if (bVar2 != null) {
                                        Intrinsics.l("confirmCartTimelineStateViewModelInjector");
                                        throw null;
                                    }
                                    bVar2.injectMembers(jVar2);
                                    yVar = jVar2;
                                    timelineState4 = timelineState4;
                                    i4 = i8;
                                    i5 = 9;
                                    r5 = 1;
                                    z4 = z9;
                                } else {
                                    i4 = i8;
                                    i5 = 9;
                                    z5 = true;
                                    z6 = z7;
                                    kVar2 = new in.swiggy.android.dash.timeline.list.viewModel.k(timelineState4, new j(this, i5));
                                    bVar = this.B;
                                    if (bVar != null) {
                                        Intrinsics.l("generalTimelineStateViewModelInjector");
                                        throw null;
                                    }
                                    bVar.injectMembers(kVar2);
                                    yVar = kVar2;
                                    z4 = z6;
                                    r5 = z5;
                                }
                                yVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(i4));
                                yVar.f40986j.f(8);
                                yVar.A.f(z4 ? 1 : 0);
                                this.U = yVar;
                                it2 = r13.iterator();
                                i6 = z4 ? 1 : 0;
                                while (true) {
                                    if (!it2.hasNext()) {
                                        i6 = -1;
                                    } else if (!(((in.swiggy.android.dash.c) it2.next()) instanceof u)) {
                                        i6++;
                                    }
                                }
                                meta3 = timelineState4.getMeta();
                                if (meta3 != null) {
                                    otpInfo = meta3.getOtpInfo();
                                } else {
                                    otpInfo = null;
                                }
                                if (i6 == -1) {
                                    u uVar4 = new u(otpInfo.getMessage(), otpInfo.getOtp());
                                    uVar4.f40927c.f(z4 ? 1 : 0);
                                    r13.add(uVar4);
                                }
                                if (this.V) {
                                    this.V = r5;
                                    kVar = kVar3;
                                    r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.f.white100));
                                    r13.add(this.U);
                                    r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                                } else {
                                    kVar = kVar3;
                                    it3 = r13.iterator();
                                    i7 = z4 ? 1 : 0;
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            i7 = -1;
                                        } else if (!(((in.swiggy.android.dash.c) it3.next()) instanceof in.swiggy.android.dash.timeline.list.viewModel.b)) {
                                            i7++;
                                        }
                                    }
                                    r13.set(i7, this.U);
                                }
                                if (orderInfo != null) {
                                    orderType = orderInfo.getOrderType();
                                } else {
                                    orderType = null;
                                }
                                this.x0 = orderType;
                                if (orderInfo != null) {
                                    status = orderInfo.getStatus();
                                } else {
                                    status = null;
                                }
                                this.y0 = status;
                                if (this.v0) {
                                    this.v0 = r5;
                                    this.w0 = r5;
                                    p();
                                    r13.addAll(this.G);
                                    io.reactivex.processors.c cVar4 = this.O;
                                    cVar4.getClass();
                                    b0 b0VarJ4 = new e0(cVar4, r5).j();
                                    s sVar4 = io.reactivex.schedulers.f.f86927c;
                                    io.reactivex.disposables.b bVarL4 = b0VarJ4.p(sVar4).i(sVar4).l(new e(new j(this, 12), 13), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(12), 15));
                                    io.reactivex.disposables.a aVar5 = this.q;
                                    aVar5.b(bVarL4);
                                    String str7 = this.n;
                                    destination = this.t0;
                                    if (destination != null) {
                                        latLngC = null;
                                    } else {
                                        latLngC = null;
                                    }
                                    boolean zB4 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.B(sharedPreferences2);
                                    boolean zA4 = this.L.a();
                                    sharedPreferences = sharedPreferences2;
                                    string = sharedPreferences.getString("swiggy_stringsVersion", "0");
                                    if (string == null) {
                                        str = "";
                                    } else {
                                        str = string;
                                    }
                                    io.reactivex.internal.operators.single.d dVar4 = new io.reactivex.internal.operators.single.d(this.I.b(new CardRequest(str7, latLngC, zB4, zA4, str, (Map<String, CardRequestMetadata>) this.M.b(sharedPreferences.getString("track_card_shown_ids", null), new TrackingViewModel$loadTrackCards$1().getType()), "DASH")).e(sVar4), io.reactivex.android.schedulers.b.a(), z4 ? 1 : 0);
                                    ConsumerSingleObserver consumerSingleObserver4 = new ConsumerSingleObserver(new e(new j(this, 10), 10), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(i5), 13));
                                    dVar4.c(consumerSingleObserver4);
                                    aVar5.b(consumerSingleObserver4);
                                    z = z4;
                                } else {
                                    sharedPreferences = sharedPreferences2;
                                    z = z4;
                                }
                                h(this.x0, this.n);
                                shareableUrl = timelineResponseData.getShareableUrl();
                                trackingService = this.H;
                                if (shareableUrl != null) {
                                    i3 = sharedPreferences.getInt("help.tooltip.shown.count", z ? 1 : 0);
                                    if (i3 < 1) {
                                        sharedPreferences.edit().putInt("help.tooltip.shown.count", i3 + 1).apply();
                                        z2 = true;
                                    } else {
                                        z2 = z ? 1 : 0;
                                    }
                                    if (!this.q0) {
                                        trackingService.a(z2, true);
                                        this.q0 = true;
                                    }
                                    this.p0 = new i(2, this, shareableUrl);
                                } else {
                                    trackingService.a(z, z);
                                    this.p0 = new in.swiggy.android.dash.timeline.list.viewModel.f(17);
                                }
                                this.r0 = timelineResponseData.getHelpBulletText();
                                r1 = z;
                                break;
                            case 893895197:
                                orderInfo = orderInfo;
                                observableInt = observableInt;
                                kVar3 = kVar3;
                                obj = obj;
                                mapViewModel = mapViewModel3;
                                i8 = 28;
                                sharedPreferences2 = sharedPreferences3;
                                z7 = false;
                                z8 = false;
                                if (type.equals("IMAGE_TEXT_BOX")) {
                                    jVar = new in.swiggy.android.dash.timeline.list.viewModel.o(timelineState4, new j(this, 6));
                                    dagger.b bVar8 = this.D;
                                    if (bVar8 == null) {
                                        Intrinsics.l("imageTextBoxStateViewModelInjector");
                                        throw null;
                                    }
                                    bVar8.injectMembers(jVar);
                                    yVar = jVar;
                                    timelineState4 = timelineState4;
                                    i4 = i8;
                                    i5 = 9;
                                    r5 = 1;
                                    z4 = z8;
                                    yVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(i4));
                                    yVar.f40986j.f(8);
                                    yVar.A.f(z4 ? 1 : 0);
                                    this.U = yVar;
                                    it2 = r13.iterator();
                                    i6 = z4 ? 1 : 0;
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            i6 = -1;
                                        } else if (!(((in.swiggy.android.dash.c) it2.next()) instanceof u)) {
                                            i6++;
                                        }
                                    }
                                    meta3 = timelineState4.getMeta();
                                    if (meta3 != null) {
                                        otpInfo = meta3.getOtpInfo();
                                    } else {
                                        otpInfo = null;
                                    }
                                    if (i6 == -1) {
                                        u uVar5 = new u(otpInfo.getMessage(), otpInfo.getOtp());
                                        uVar5.f40927c.f(z4 ? 1 : 0);
                                        r13.add(uVar5);
                                    }
                                    if (this.V) {
                                        this.V = r5;
                                        kVar = kVar3;
                                        r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.f.white100));
                                        r13.add(this.U);
                                        r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                                    } else {
                                        kVar = kVar3;
                                        it3 = r13.iterator();
                                        i7 = z4 ? 1 : 0;
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                i7 = -1;
                                            } else if (!(((in.swiggy.android.dash.c) it3.next()) instanceof in.swiggy.android.dash.timeline.list.viewModel.b)) {
                                                i7++;
                                            }
                                        }
                                        r13.set(i7, this.U);
                                    }
                                    if (orderInfo != null) {
                                        orderType = orderInfo.getOrderType();
                                    } else {
                                        orderType = null;
                                    }
                                    this.x0 = orderType;
                                    if (orderInfo != null) {
                                        status = orderInfo.getStatus();
                                    } else {
                                        status = null;
                                    }
                                    this.y0 = status;
                                    if (this.v0) {
                                        this.v0 = r5;
                                        this.w0 = r5;
                                        p();
                                        r13.addAll(this.G);
                                        io.reactivex.processors.c cVar5 = this.O;
                                        cVar5.getClass();
                                        b0 b0VarJ5 = new e0(cVar5, r5).j();
                                        s sVar5 = io.reactivex.schedulers.f.f86927c;
                                        io.reactivex.disposables.b bVarL5 = b0VarJ5.p(sVar5).i(sVar5).l(new e(new j(this, 12), 13), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(12), 15));
                                        io.reactivex.disposables.a aVar6 = this.q;
                                        aVar6.b(bVarL5);
                                        String str8 = this.n;
                                        destination = this.t0;
                                        if (destination != null) {
                                            latLngC = null;
                                        } else {
                                            latLngC = null;
                                        }
                                        boolean zB5 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.B(sharedPreferences2);
                                        boolean zA5 = this.L.a();
                                        sharedPreferences = sharedPreferences2;
                                        string = sharedPreferences.getString("swiggy_stringsVersion", "0");
                                        if (string == null) {
                                            str = "";
                                        } else {
                                            str = string;
                                        }
                                        io.reactivex.internal.operators.single.d dVar5 = new io.reactivex.internal.operators.single.d(this.I.b(new CardRequest(str8, latLngC, zB5, zA5, str, (Map<String, CardRequestMetadata>) this.M.b(sharedPreferences.getString("track_card_shown_ids", null), new TrackingViewModel$loadTrackCards$1().getType()), "DASH")).e(sVar5), io.reactivex.android.schedulers.b.a(), z4 ? 1 : 0);
                                        ConsumerSingleObserver consumerSingleObserver5 = new ConsumerSingleObserver(new e(new j(this, 10), 10), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(i5), 13));
                                        dVar5.c(consumerSingleObserver5);
                                        aVar6.b(consumerSingleObserver5);
                                        z = z4;
                                    } else {
                                        sharedPreferences = sharedPreferences2;
                                        z = z4;
                                    }
                                    h(this.x0, this.n);
                                    shareableUrl = timelineResponseData.getShareableUrl();
                                    trackingService = this.H;
                                    if (shareableUrl != null) {
                                        i3 = sharedPreferences.getInt("help.tooltip.shown.count", z ? 1 : 0);
                                        if (i3 < 1) {
                                            sharedPreferences.edit().putInt("help.tooltip.shown.count", i3 + 1).apply();
                                            z2 = true;
                                        } else {
                                            z2 = z ? 1 : 0;
                                        }
                                        if (!this.q0) {
                                            trackingService.a(z2, true);
                                            this.q0 = true;
                                        }
                                        this.p0 = new i(2, this, shareableUrl);
                                    } else {
                                        trackingService.a(z, z);
                                        this.p0 = new in.swiggy.android.dash.timeline.list.viewModel.f(17);
                                    }
                                    this.r0 = timelineResponseData.getHelpBulletText();
                                    r1 = z;
                                }
                                i4 = i8;
                                i5 = 9;
                                z5 = true;
                                z6 = z7;
                                kVar2 = new in.swiggy.android.dash.timeline.list.viewModel.k(timelineState4, new j(this, i5));
                                bVar = this.B;
                                if (bVar != null) {
                                    Intrinsics.l("generalTimelineStateViewModelInjector");
                                    throw null;
                                }
                                bVar.injectMembers(kVar2);
                                yVar = kVar2;
                                z4 = z6;
                                r5 = z5;
                                yVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(i4));
                                yVar.f40986j.f(8);
                                yVar.A.f(z4 ? 1 : 0);
                                this.U = yVar;
                                it2 = r13.iterator();
                                i6 = z4 ? 1 : 0;
                                while (true) {
                                    if (!it2.hasNext()) {
                                        i6 = -1;
                                    } else if (!(((in.swiggy.android.dash.c) it2.next()) instanceof u)) {
                                        i6++;
                                    }
                                }
                                meta3 = timelineState4.getMeta();
                                if (meta3 != null) {
                                    otpInfo = meta3.getOtpInfo();
                                } else {
                                    otpInfo = null;
                                }
                                if (i6 == -1) {
                                    u uVar6 = new u(otpInfo.getMessage(), otpInfo.getOtp());
                                    uVar6.f40927c.f(z4 ? 1 : 0);
                                    r13.add(uVar6);
                                }
                                if (this.V) {
                                    this.V = r5;
                                    kVar = kVar3;
                                    r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.f.white100));
                                    r13.add(this.U);
                                    r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                                } else {
                                    kVar = kVar3;
                                    it3 = r13.iterator();
                                    i7 = z4 ? 1 : 0;
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            i7 = -1;
                                        } else if (!(((in.swiggy.android.dash.c) it3.next()) instanceof in.swiggy.android.dash.timeline.list.viewModel.b)) {
                                            i7++;
                                        }
                                    }
                                    r13.set(i7, this.U);
                                }
                                if (orderInfo != null) {
                                    orderType = orderInfo.getOrderType();
                                } else {
                                    orderType = null;
                                }
                                this.x0 = orderType;
                                if (orderInfo != null) {
                                    status = orderInfo.getStatus();
                                } else {
                                    status = null;
                                }
                                this.y0 = status;
                                if (this.v0) {
                                    this.v0 = r5;
                                    this.w0 = r5;
                                    p();
                                    r13.addAll(this.G);
                                    io.reactivex.processors.c cVar6 = this.O;
                                    cVar6.getClass();
                                    b0 b0VarJ6 = new e0(cVar6, r5).j();
                                    s sVar6 = io.reactivex.schedulers.f.f86927c;
                                    io.reactivex.disposables.b bVarL6 = b0VarJ6.p(sVar6).i(sVar6).l(new e(new j(this, 12), 13), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(12), 15));
                                    io.reactivex.disposables.a aVar7 = this.q;
                                    aVar7.b(bVarL6);
                                    String str9 = this.n;
                                    destination = this.t0;
                                    if (destination != null) {
                                        latLngC = null;
                                    } else {
                                        latLngC = null;
                                    }
                                    boolean zB6 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.B(sharedPreferences2);
                                    boolean zA6 = this.L.a();
                                    sharedPreferences = sharedPreferences2;
                                    string = sharedPreferences.getString("swiggy_stringsVersion", "0");
                                    if (string == null) {
                                        str = "";
                                    } else {
                                        str = string;
                                    }
                                    io.reactivex.internal.operators.single.d dVar6 = new io.reactivex.internal.operators.single.d(this.I.b(new CardRequest(str9, latLngC, zB6, zA6, str, (Map<String, CardRequestMetadata>) this.M.b(sharedPreferences.getString("track_card_shown_ids", null), new TrackingViewModel$loadTrackCards$1().getType()), "DASH")).e(sVar6), io.reactivex.android.schedulers.b.a(), z4 ? 1 : 0);
                                    ConsumerSingleObserver consumerSingleObserver6 = new ConsumerSingleObserver(new e(new j(this, 10), 10), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(i5), 13));
                                    dVar6.c(consumerSingleObserver6);
                                    aVar7.b(consumerSingleObserver6);
                                    z = z4;
                                } else {
                                    sharedPreferences = sharedPreferences2;
                                    z = z4;
                                }
                                h(this.x0, this.n);
                                shareableUrl = timelineResponseData.getShareableUrl();
                                trackingService = this.H;
                                if (shareableUrl != null) {
                                    i3 = sharedPreferences.getInt("help.tooltip.shown.count", z ? 1 : 0);
                                    if (i3 < 1) {
                                        sharedPreferences.edit().putInt("help.tooltip.shown.count", i3 + 1).apply();
                                        z2 = true;
                                    } else {
                                        z2 = z ? 1 : 0;
                                    }
                                    if (!this.q0) {
                                        trackingService.a(z2, true);
                                        this.q0 = true;
                                    }
                                    this.p0 = new i(2, this, shareableUrl);
                                } else {
                                    trackingService.a(z, z);
                                    this.p0 = new in.swiggy.android.dash.timeline.list.viewModel.f(17);
                                }
                                this.r0 = timelineResponseData.getHelpBulletText();
                                r1 = z;
                                break;
                                break;
                            case 2053115575:
                                orderInfo = orderInfo;
                                observableInt = observableInt;
                                kVar3 = kVar3;
                                obj = obj;
                                mapViewModel = mapViewModel3;
                                i8 = 28;
                                sharedPreferences2 = sharedPreferences3;
                                z7 = false;
                                z9 = false;
                                if (type.equals("TRACKING")) {
                                    OrderInfo orderInfo3 = orderInfo;
                                    jVar2 = new in.swiggy.android.dash.timeline.list.viewModel.j(timelineState4, this.n, 400002, orderInfo3, str3, new j(this, 2), new j(this, 3));
                                    orderInfo = orderInfo3;
                                    bVar2 = this.A;
                                    if (bVar2 != null) {
                                        Intrinsics.l("confirmCartTimelineStateViewModelInjector");
                                        throw null;
                                    }
                                    bVar2.injectMembers(jVar2);
                                    yVar = jVar2;
                                    timelineState4 = timelineState4;
                                    i4 = i8;
                                    i5 = 9;
                                    r5 = 1;
                                    z4 = z9;
                                } else {
                                    i4 = i8;
                                    i5 = 9;
                                    z5 = true;
                                    z6 = z7;
                                    kVar2 = new in.swiggy.android.dash.timeline.list.viewModel.k(timelineState4, new j(this, i5));
                                    bVar = this.B;
                                    if (bVar != null) {
                                        Intrinsics.l("generalTimelineStateViewModelInjector");
                                        throw null;
                                    }
                                    bVar.injectMembers(kVar2);
                                    yVar = kVar2;
                                    z4 = z6;
                                    r5 = z5;
                                }
                                yVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(i4));
                                yVar.f40986j.f(8);
                                yVar.A.f(z4 ? 1 : 0);
                                this.U = yVar;
                                it2 = r13.iterator();
                                i6 = z4 ? 1 : 0;
                                while (true) {
                                    if (!it2.hasNext()) {
                                        i6 = -1;
                                    } else if (!(((in.swiggy.android.dash.c) it2.next()) instanceof u)) {
                                        i6++;
                                    }
                                }
                                meta3 = timelineState4.getMeta();
                                if (meta3 != null) {
                                    otpInfo = meta3.getOtpInfo();
                                } else {
                                    otpInfo = null;
                                }
                                if (i6 == -1) {
                                    u uVar7 = new u(otpInfo.getMessage(), otpInfo.getOtp());
                                    uVar7.f40927c.f(z4 ? 1 : 0);
                                    r13.add(uVar7);
                                }
                                if (this.V) {
                                    this.V = r5;
                                    kVar = kVar3;
                                    r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.f.white100));
                                    r13.add(this.U);
                                    r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                                } else {
                                    kVar = kVar3;
                                    it3 = r13.iterator();
                                    i7 = z4 ? 1 : 0;
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            i7 = -1;
                                        } else if (!(((in.swiggy.android.dash.c) it3.next()) instanceof in.swiggy.android.dash.timeline.list.viewModel.b)) {
                                            i7++;
                                        }
                                    }
                                    r13.set(i7, this.U);
                                }
                                if (orderInfo != null) {
                                    orderType = orderInfo.getOrderType();
                                } else {
                                    orderType = null;
                                }
                                this.x0 = orderType;
                                if (orderInfo != null) {
                                    status = orderInfo.getStatus();
                                } else {
                                    status = null;
                                }
                                this.y0 = status;
                                if (this.v0) {
                                    this.v0 = r5;
                                    this.w0 = r5;
                                    p();
                                    r13.addAll(this.G);
                                    io.reactivex.processors.c cVar7 = this.O;
                                    cVar7.getClass();
                                    b0 b0VarJ7 = new e0(cVar7, r5).j();
                                    s sVar7 = io.reactivex.schedulers.f.f86927c;
                                    io.reactivex.disposables.b bVarL7 = b0VarJ7.p(sVar7).i(sVar7).l(new e(new j(this, 12), 13), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(12), 15));
                                    io.reactivex.disposables.a aVar8 = this.q;
                                    aVar8.b(bVarL7);
                                    String str10 = this.n;
                                    destination = this.t0;
                                    if (destination != null) {
                                        latLngC = null;
                                    } else {
                                        latLngC = null;
                                    }
                                    boolean zB7 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.B(sharedPreferences2);
                                    boolean zA7 = this.L.a();
                                    sharedPreferences = sharedPreferences2;
                                    string = sharedPreferences.getString("swiggy_stringsVersion", "0");
                                    if (string == null) {
                                        str = "";
                                    } else {
                                        str = string;
                                    }
                                    io.reactivex.internal.operators.single.d dVar7 = new io.reactivex.internal.operators.single.d(this.I.b(new CardRequest(str10, latLngC, zB7, zA7, str, (Map<String, CardRequestMetadata>) this.M.b(sharedPreferences.getString("track_card_shown_ids", null), new TrackingViewModel$loadTrackCards$1().getType()), "DASH")).e(sVar7), io.reactivex.android.schedulers.b.a(), z4 ? 1 : 0);
                                    ConsumerSingleObserver consumerSingleObserver7 = new ConsumerSingleObserver(new e(new j(this, 10), 10), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(i5), 13));
                                    dVar7.c(consumerSingleObserver7);
                                    aVar8.b(consumerSingleObserver7);
                                    z = z4;
                                } else {
                                    sharedPreferences = sharedPreferences2;
                                    z = z4;
                                }
                                h(this.x0, this.n);
                                shareableUrl = timelineResponseData.getShareableUrl();
                                trackingService = this.H;
                                if (shareableUrl != null) {
                                    i3 = sharedPreferences.getInt("help.tooltip.shown.count", z ? 1 : 0);
                                    if (i3 < 1) {
                                        sharedPreferences.edit().putInt("help.tooltip.shown.count", i3 + 1).apply();
                                        z2 = true;
                                    } else {
                                        z2 = z ? 1 : 0;
                                    }
                                    if (!this.q0) {
                                        trackingService.a(z2, true);
                                        this.q0 = true;
                                    }
                                    this.p0 = new i(2, this, shareableUrl);
                                } else {
                                    trackingService.a(z, z);
                                    this.p0 = new in.swiggy.android.dash.timeline.list.viewModel.f(17);
                                }
                                this.r0 = timelineResponseData.getHelpBulletText();
                                r1 = z;
                                break;
                            case 2084152514:
                                if (type.equals("GENERIC_TYPE")) {
                                    orderInfo = orderInfo;
                                    kVar3 = kVar3;
                                    obj = obj;
                                    observableInt = observableInt;
                                    mapViewModel = mapViewModel3;
                                    i8 = 28;
                                    sharedPreferences2 = sharedPreferences3;
                                    z8 = false;
                                    jVar = new in.swiggy.android.dash.timeline.list.viewModel.m(this.n, orderInfo, headerInfo, timelineState4, str3, 400002, new in.swiggy.android.dagger.generated.c(8), new j(this, 8));
                                    timelineState4 = timelineState4;
                                    dagger.b bVar9 = this.E;
                                    if (bVar9 == null) {
                                        Intrinsics.l("genericTimelineStateViewModelInjector");
                                        throw null;
                                    }
                                    bVar9.injectMembers(jVar);
                                    yVar = jVar;
                                    timelineState4 = timelineState4;
                                    i4 = i8;
                                    i5 = 9;
                                    r5 = 1;
                                    z4 = z8;
                                    yVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(i4));
                                    yVar.f40986j.f(8);
                                    yVar.A.f(z4 ? 1 : 0);
                                    this.U = yVar;
                                    it2 = r13.iterator();
                                    i6 = z4 ? 1 : 0;
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            i6 = -1;
                                        } else if (!(((in.swiggy.android.dash.c) it2.next()) instanceof u)) {
                                            i6++;
                                        }
                                    }
                                    meta3 = timelineState4.getMeta();
                                    if (meta3 != null) {
                                        otpInfo = meta3.getOtpInfo();
                                    } else {
                                        otpInfo = null;
                                    }
                                    if (i6 == -1) {
                                        u uVar8 = new u(otpInfo.getMessage(), otpInfo.getOtp());
                                        uVar8.f40927c.f(z4 ? 1 : 0);
                                        r13.add(uVar8);
                                    }
                                    if (this.V) {
                                        this.V = r5;
                                        kVar = kVar3;
                                        r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.f.white100));
                                        r13.add(this.U);
                                        r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                                    } else {
                                        kVar = kVar3;
                                        it3 = r13.iterator();
                                        i7 = z4 ? 1 : 0;
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                i7 = -1;
                                            } else if (!(((in.swiggy.android.dash.c) it3.next()) instanceof in.swiggy.android.dash.timeline.list.viewModel.b)) {
                                                i7++;
                                            }
                                        }
                                        r13.set(i7, this.U);
                                    }
                                    if (orderInfo != null) {
                                        orderType = orderInfo.getOrderType();
                                    } else {
                                        orderType = null;
                                    }
                                    this.x0 = orderType;
                                    if (orderInfo != null) {
                                        status = orderInfo.getStatus();
                                    } else {
                                        status = null;
                                    }
                                    this.y0 = status;
                                    if (this.v0) {
                                        this.v0 = r5;
                                        this.w0 = r5;
                                        p();
                                        r13.addAll(this.G);
                                        io.reactivex.processors.c cVar8 = this.O;
                                        cVar8.getClass();
                                        b0 b0VarJ8 = new e0(cVar8, r5).j();
                                        s sVar8 = io.reactivex.schedulers.f.f86927c;
                                        io.reactivex.disposables.b bVarL8 = b0VarJ8.p(sVar8).i(sVar8).l(new e(new j(this, 12), 13), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(12), 15));
                                        io.reactivex.disposables.a aVar9 = this.q;
                                        aVar9.b(bVarL8);
                                        String str11 = this.n;
                                        destination = this.t0;
                                        if (destination != null) {
                                            latLngC = null;
                                        } else {
                                            latLngC = null;
                                        }
                                        boolean zB8 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.B(sharedPreferences2);
                                        boolean zA8 = this.L.a();
                                        sharedPreferences = sharedPreferences2;
                                        string = sharedPreferences.getString("swiggy_stringsVersion", "0");
                                        if (string == null) {
                                            str = "";
                                        } else {
                                            str = string;
                                        }
                                        io.reactivex.internal.operators.single.d dVar8 = new io.reactivex.internal.operators.single.d(this.I.b(new CardRequest(str11, latLngC, zB8, zA8, str, (Map<String, CardRequestMetadata>) this.M.b(sharedPreferences.getString("track_card_shown_ids", null), new TrackingViewModel$loadTrackCards$1().getType()), "DASH")).e(sVar8), io.reactivex.android.schedulers.b.a(), z4 ? 1 : 0);
                                        ConsumerSingleObserver consumerSingleObserver8 = new ConsumerSingleObserver(new e(new j(this, 10), 10), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(i5), 13));
                                        dVar8.c(consumerSingleObserver8);
                                        aVar9.b(consumerSingleObserver8);
                                        z = z4;
                                    } else {
                                        sharedPreferences = sharedPreferences2;
                                        z = z4;
                                    }
                                    h(this.x0, this.n);
                                    shareableUrl = timelineResponseData.getShareableUrl();
                                    trackingService = this.H;
                                    if (shareableUrl != null) {
                                        i3 = sharedPreferences.getInt("help.tooltip.shown.count", z ? 1 : 0);
                                        if (i3 < 1) {
                                            sharedPreferences.edit().putInt("help.tooltip.shown.count", i3 + 1).apply();
                                            z2 = true;
                                        } else {
                                            z2 = z ? 1 : 0;
                                        }
                                        if (!this.q0) {
                                            trackingService.a(z2, true);
                                            this.q0 = true;
                                        }
                                        this.p0 = new i(2, this, shareableUrl);
                                    } else {
                                        trackingService.a(z, z);
                                        this.p0 = new in.swiggy.android.dash.timeline.list.viewModel.f(17);
                                    }
                                    this.r0 = timelineResponseData.getHelpBulletText();
                                    r1 = z;
                                    break;
                                }
                            default:
                                mapViewModel = mapViewModel3;
                                break;
                        }
                    } else {
                        mapViewModel = mapViewModel3;
                    }
                    i5 = 9;
                    z5 = true;
                    sharedPreferences2 = sharedPreferences3;
                    z6 = false;
                    i4 = 28;
                    kVar2 = new in.swiggy.android.dash.timeline.list.viewModel.k(timelineState4, new j(this, i5));
                    bVar = this.B;
                    if (bVar != null) {
                        Intrinsics.l("generalTimelineStateViewModelInjector");
                        throw null;
                    }
                    bVar.injectMembers(kVar2);
                    yVar = kVar2;
                    z4 = z6;
                    r5 = z5;
                    yVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(i4));
                    yVar.f40986j.f(8);
                    yVar.A.f(z4 ? 1 : 0);
                    this.U = yVar;
                    it2 = r13.iterator();
                    i6 = z4 ? 1 : 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i6 = -1;
                        } else if (!(((in.swiggy.android.dash.c) it2.next()) instanceof u)) {
                            i6++;
                        }
                    }
                    meta3 = timelineState4.getMeta();
                    if (meta3 != null) {
                        otpInfo = meta3.getOtpInfo();
                    } else {
                        otpInfo = null;
                    }
                    if (i6 == -1) {
                        u uVar9 = new u(otpInfo.getMessage(), otpInfo.getOtp());
                        uVar9.f40927c.f(z4 ? 1 : 0);
                        r13.add(uVar9);
                    }
                    if (this.V) {
                        this.V = r5;
                        kVar = kVar3;
                        r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.f.white100));
                        r13.add(this.U);
                        r13.add(new c0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                    } else {
                        kVar = kVar3;
                        it3 = r13.iterator();
                        i7 = z4 ? 1 : 0;
                        while (true) {
                            if (!it3.hasNext()) {
                                i7 = -1;
                            } else if (!(((in.swiggy.android.dash.c) it3.next()) instanceof in.swiggy.android.dash.timeline.list.viewModel.b)) {
                                i7++;
                            }
                        }
                        r13.set(i7, this.U);
                    }
                    if (orderInfo != null) {
                        orderType = orderInfo.getOrderType();
                    } else {
                        orderType = null;
                    }
                    this.x0 = orderType;
                    if (orderInfo != null) {
                        status = orderInfo.getStatus();
                    } else {
                        status = null;
                    }
                    this.y0 = status;
                    if (this.v0) {
                        this.v0 = r5;
                        this.w0 = r5;
                        p();
                        r13.addAll(this.G);
                        io.reactivex.processors.c cVar9 = this.O;
                        cVar9.getClass();
                        b0 b0VarJ9 = new e0(cVar9, r5).j();
                        s sVar9 = io.reactivex.schedulers.f.f86927c;
                        io.reactivex.disposables.b bVarL9 = b0VarJ9.p(sVar9).i(sVar9).l(new e(new j(this, 12), 13), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(12), 15));
                        io.reactivex.disposables.a aVar10 = this.q;
                        aVar10.b(bVarL9);
                        String str12 = this.n;
                        destination = this.t0;
                        if (destination != null) {
                            latLngC = null;
                        } else {
                            latLngC = null;
                        }
                        boolean zB9 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.B(sharedPreferences2);
                        boolean zA9 = this.L.a();
                        sharedPreferences = sharedPreferences2;
                        string = sharedPreferences.getString("swiggy_stringsVersion", "0");
                        if (string == null) {
                            str = "";
                        } else {
                            str = string;
                        }
                        io.reactivex.internal.operators.single.d dVar9 = new io.reactivex.internal.operators.single.d(this.I.b(new CardRequest(str12, latLngC, zB9, zA9, str, (Map<String, CardRequestMetadata>) this.M.b(sharedPreferences.getString("track_card_shown_ids", null), new TrackingViewModel$loadTrackCards$1().getType()), "DASH")).e(sVar9), io.reactivex.android.schedulers.b.a(), z4 ? 1 : 0);
                        ConsumerSingleObserver consumerSingleObserver9 = new ConsumerSingleObserver(new e(new j(this, 10), 10), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(i5), 13));
                        dVar9.c(consumerSingleObserver9);
                        aVar10.b(consumerSingleObserver9);
                        z = z4;
                    } else {
                        sharedPreferences = sharedPreferences2;
                        z = z4;
                    }
                    h(this.x0, this.n);
                    shareableUrl = timelineResponseData.getShareableUrl();
                    trackingService = this.H;
                    if (shareableUrl != null) {
                        i3 = sharedPreferences.getInt("help.tooltip.shown.count", z ? 1 : 0);
                        if (i3 < 1) {
                            sharedPreferences.edit().putInt("help.tooltip.shown.count", i3 + 1).apply();
                            z2 = true;
                        } else {
                            z2 = z ? 1 : 0;
                        }
                        if (!this.q0) {
                            trackingService.a(z2, true);
                            this.q0 = true;
                        }
                        this.p0 = new i(2, this, shareableUrl);
                    } else {
                        trackingService.a(z, z);
                        this.p0 = new in.swiggy.android.dash.timeline.list.viewModel.f(17);
                    }
                    this.r0 = timelineResponseData.getHelpBulletText();
                    r1 = z;
                } else {
                    obj = "ACTIVE";
                    orderInfo = orderInfo;
                    mapViewModel = mapViewModel3;
                    observableInt = observableInt;
                    kVar = kVar3;
                    r1 = 0;
                }
                List<TimelineState> timelineState6 = timelineResponseData.getTimelineState();
                if (timelineState6 != null) {
                    id = "";
                    for (TimelineState timelineState7 : timelineState6) {
                        Object obj2 = obj;
                        if (Intrinsics.e(timelineState7.getStatus(), obj2) && ((meta2 = timelineState7.getMeta()) == null || (imageInfo = meta2.getImageInfo()) == null || (images = imageInfo.getImages()) == 0 || (image = (Image) images.get(r1)) == null || (id = image.getId()) == null)) {
                            id = "";
                        }
                        obj = obj2;
                    }
                } else {
                    id = "";
                }
                if (StringsKt.T(id)) {
                    OrderInfo orderInfo4 = timelineResponseData.getOrderInfo();
                    boolean zE2 = Intrinsics.e(orderInfo4 != null ? orderInfo4.getStatus() : null, "CANCELLED");
                    ObservableField observableField4 = this.b0;
                    if (zE2) {
                        observableField4.f(kVar.f(in.swiggy.android.dash.g.terminal_order_cancelled));
                    }
                    if (Intrinsics.e(orderInfo4 != null ? orderInfo4.getStatus() : null, "DELIVERY_DELIVERED")) {
                        observableField4.f(kVar.f(in.swiggy.android.dash.g.terminal_order_delivered));
                    }
                } else {
                    this.a0.f(id);
                }
                if (Intrinsics.e(orderInfo != null ? orderInfo.getStatus() : null, "CANCELLED")) {
                    n();
                    a();
                    it = r13.iterator();
                    r9 = r1;
                    while (true) {
                        if (it.hasNext()) {
                            r9 = -1;
                        } else if (((in.swiggy.android.dash.c) it.next()) instanceof u) {
                            r9++;
                        }
                    }
                    if (r9 != -1) {
                        Object obj3 = r13.get(r9);
                        obj3.getClass();
                        ((u) obj3).f40927c.f(8);
                    }
                    i2 = this.d0;
                    observableInt.f(i2);
                    mapViewModel2 = mapViewModel;
                    if (mapViewModel2.f41301g != null) {
                        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(mapViewModel2, "bottomPadding", mapViewModel2.n, i2);
                        objectAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
                        objectAnimatorOfInt.addListener(new in.swiggy.android.dash.tracking.map.i(mapViewModel2, i2, r1));
                        objectAnimatorOfInt.setDuration(200L);
                        objectAnimatorOfInt.start();
                    }
                    this.W.f(r1);
                    hVar = mapViewModel2.f41300f;
                    gVar = hVar.f41334j;
                    if (gVar != null) {
                        gVar.b();
                    }
                    if ((hVar.f41326a & 16) != 0 && (eVar = hVar.f41332h) != null) {
                        eVar.c();
                    }
                    mapViewModel2.m(null);
                    this.i0 = r1;
                    this.j0.f(r1);
                    this.k0.f(r1);
                    this.c0.f(Integer.valueOf((int) r1));
                    ((in.swiggy.android.repositories.saveablecontexts.f) this.v).R.onNext(Boolean.TRUE);
                    this.I0.f41275d.f(r1);
                } else if (Intrinsics.e(orderInfo != null ? orderInfo.getStatus() : null, "DELIVERY_DELIVERED")) {
                    n();
                    a();
                    it = r13.iterator();
                    r9 = r1;
                    while (true) {
                        if (it.hasNext()) {
                            r9 = -1;
                        } else if (((in.swiggy.android.dash.c) it.next()) instanceof u) {
                            r9++;
                        }
                    }
                    if (r9 != -1) {
                        Object obj4 = r13.get(r9);
                        obj4.getClass();
                        ((u) obj4).f40927c.f(8);
                    }
                    i2 = this.d0;
                    observableInt.f(i2);
                    mapViewModel2 = mapViewModel;
                    if (mapViewModel2.f41301g != null) {
                        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(mapViewModel2, "bottomPadding", mapViewModel2.n, i2);
                        objectAnimatorOfInt2.setInterpolator(new DecelerateInterpolator());
                        objectAnimatorOfInt2.addListener(new in.swiggy.android.dash.tracking.map.i(mapViewModel2, i2, r1));
                        objectAnimatorOfInt2.setDuration(200L);
                        objectAnimatorOfInt2.start();
                    }
                    this.W.f(r1);
                    hVar = mapViewModel2.f41300f;
                    gVar = hVar.f41334j;
                    if (gVar != null) {
                        gVar.b();
                    }
                    if ((hVar.f41326a & 16) != 0) {
                        eVar.c();
                    }
                    mapViewModel2.m(null);
                    this.i0 = r1;
                    this.j0.f(r1);
                    this.k0.f(r1);
                    this.c0.f(Integer.valueOf((int) r1));
                    ((in.swiggy.android.repositories.saveablecontexts.f) this.v).R.onNext(Boolean.TRUE);
                    this.I0.f41275d.f(r1);
                }
                orderInfo = orderInfo;
            }
        }
        OrderInfo orderInfo5 = orderInfo;
        if (Intrinsics.e(orderInfo5 != null ? orderInfo5.getStatus() : null, "DELIVERY_PICKEDUP")) {
            in.swiggy.android.dash.timeline.list.viewModel.b bVar10 = this.U;
            str2 = ((bVar10 == null || (timelineState = bVar10.x) == null || (meta = timelineState.getMeta()) == null || (paymentInfo = meta.getPaymentInfo()) == null) ? null : paymentInfo.getPaymentLink()) == null ? "paid" : "to-pay";
        }
        aVar.a(this.y.f(9999, in.swiggy.android.dash.timeline.c.c(orderInfo5 != null ? orderInfo5.getOrderType() : null), orderInfo5 != null ? orderInfo5.getStatus() : null, this.n, str2));
    }

    @Override // in.swiggy.android.dash.timeline.c
    public final void l() {
        super.l();
        n();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.z0;
        int i2 = (int) ((jCurrentTimeMillis - j2) / 1000);
        if (!this.A0 || j2 <= 0 || i2 <= 0) {
            return;
        }
        String str = this.n;
        in.swiggy.android.analytics.interfaces.a aVar = this.E0;
        aVar.a(aVar.t("go-track", "impression-dash-track-foreground-time", str, i2));
        w.e("n", "activity foreground time " + i2);
        this.A0 = false;
        this.z0 = 0L;
    }

    @Override // in.swiggy.android.dash.timeline.c
    public final void m() {
        super.m();
        if (this.R.f41301g != null) {
            q();
        }
        this.A0 = true;
        this.z0 = System.currentTimeMillis();
    }

    public final void n() {
        io.reactivex.disposables.b bVar = this.g0;
        if (bVar == null || bVar.isDisposed()) {
            bVar = null;
        }
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public final String o() {
        String time;
        List timelineState;
        String title;
        HeaderInfo headerInfo;
        TimelineHeaderInfo timelineHeader;
        TimelineResponseData timelineResponseData = this.P;
        String str = RegionUtil.REGION_STRING_NA;
        if (timelineResponseData == null || (headerInfo = timelineResponseData.getHeaderInfo()) == null || (timelineHeader = headerInfo.getTimelineHeader()) == null || (time = timelineHeader.getTime()) == null) {
            time = RegionUtil.REGION_STRING_NA;
        }
        TimelineResponseData timelineResponseData2 = this.P;
        if (timelineResponseData2 != null && (timelineState = timelineResponseData2.getTimelineState()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : timelineState) {
                if (Intrinsics.e(((TimelineState) obj).getStatus(), "ACTIVE")) {
                    arrayList.add(obj);
                }
            }
            TimelineState timelineState2 = (TimelineState) arrayList.get(0);
            if (timelineState2 != null && (title = timelineState2.getTitle()) != null) {
                str = title;
            }
        }
        return defpackage.w.m(str, " , ", time);
    }

    public final void p() {
        int i2;
        HeaderInfo headerInfo;
        TrackingHeaderInfo trackingHeader;
        HeaderInstruction instruction;
        List spans;
        DashLocation location;
        DashLocation location2;
        if (this.u0 && this.w0) {
            String str = Intrinsics.e(this.x0, OrderInfo.ORDER_TYPE_PUDO) ? "icon.type.pudo" : "icon.type.normal";
            Destination destination = this.t0;
            Boolean boolValueOf = null;
            if ("Home".equalsIgnoreCase(destination != null ? destination.getAnnotation() : null)) {
                i2 = 1;
            } else {
                Destination destination2 = this.t0;
                if ("Work".equalsIgnoreCase(destination2 != null ? destination2.getAnnotation() : null)) {
                    i2 = 2;
                } else {
                    Destination destination3 = this.t0;
                    i2 = "Friends and Family".equalsIgnoreCase(destination3 != null ? destination3.getAnnotation() : null) ? 4 : 3;
                }
            }
            Destination destination4 = this.t0;
            LatLng latLngC = (destination4 == null || (location2 = destination4.getLocation()) == null) ? null : location2.c();
            Destination destination5 = this.s0;
            LatLng latLngC2 = (destination5 == null || (location = destination5.getLocation()) == null) ? null : location.c();
            String strG = o.G(this.t0);
            Integer numValueOf = Integer.valueOf(i2);
            String strG2 = o.G(this.s0);
            TimelineResponseData timelineResponseData = this.Q;
            OrderInfo orderInfo = timelineResponseData != null ? timelineResponseData.getOrderInfo() : null;
            if (timelineResponseData != null && (headerInfo = timelineResponseData.getHeaderInfo()) != null && (trackingHeader = headerInfo.getTrackingHeader()) != null && (instruction = trackingHeader.getInstruction()) != null && (spans = instruction.getSpans()) != null) {
                boolValueOf = Boolean.valueOf(!spans.isEmpty());
            }
            MapViewModel.l(this.R, latLngC, latLngC2, strG, numValueOf, strG2, str, orderInfo, Intrinsics.e(boolValueOf, Boolean.TRUE), 64);
            q();
        }
    }

    public final void q() {
        String str;
        n();
        if (Intrinsics.e(this.y0, "DELIVERY_DELIVERED") || Intrinsics.e(this.y0, "CANCELLED") || Intrinsics.e(this.y0, "FAILED") || (str = this.n) == null) {
            return;
        }
        io.reactivex.j jVarInterval = io.reactivex.j.interval(0L, 20L, TimeUnit.SECONDS);
        s sVar = io.reactivex.schedulers.f.b;
        io.reactivex.disposables.b bVarSubscribe = jVarInterval.subscribeOn(sVar).observeOn(sVar).subscribe(new e(new d(this, str, 1), 14), new e(new in.swiggy.android.dagger.generated.c(13), 15));
        this.g0 = bVarSubscribe;
        if (bVarSubscribe != null) {
            this.q.b(bVarSubscribe);
        }
    }

    public final void r() {
        String str = this.n;
        if (str != null) {
            TrackingService trackingService = this.H;
            trackingService.getClass();
            FragmentActivity activity = trackingService.f41206a.getActivity();
            activity.getClass();
            DashActivity dashActivity = (DashActivity) activity;
            q1 q1VarBeginTransaction = dashActivity.getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.getClass();
            if (dashActivity.getSupportFragmentManager().findFragmentByTag("OrderDetailsFragment") == null) {
                OrderDetailsFragment orderDetailsFragment = new OrderDetailsFragment();
                Bundle bundle = new Bundle();
                bundle.putString("ORDER_ID", str);
                orderDetailsFragment.setArguments(bundle);
                q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, orderDetailsFragment, "OrderDetailsFragment", 1);
                q1VarBeginTransaction.d("OrderDetailsFragment");
            } else {
                dashActivity.getSupportFragmentManager().popBackStack("OrderDetailsFragment", 0);
            }
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
    }

    public final void s() {
        OrderInfo orderInfo;
        String orderType = null;
        orderType = null;
        if (Intrinsics.e(this.o, "GUEST")) {
            BulletTextDialogueData bulletTextDialogueData = this.r0;
            String title = bulletTextDialogueData != null ? bulletTextDialogueData.getTitle() : null;
            BulletTextDialogueData bulletTextDialogueData2 = this.r0;
            ArrayList bulletTextList = bulletTextDialogueData2 != null ? bulletTextDialogueData2.getBulletTextList() : null;
            Function2 function2 = new Function2() { // from class: in.swiggy.android.dash.tracking.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    String str = (String) obj;
                    ArrayList<String> arrayList = (ArrayList) obj2;
                    str.getClass();
                    arrayList.getClass();
                    TrackingService trackingService = this.f41293a.H;
                    trackingService.getClass();
                    FragmentActivity activity = trackingService.f41206a.getActivity();
                    if (activity != null) {
                        q1 q1VarBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
                        q1VarBeginTransaction.getClass();
                        if (activity.getSupportFragmentManager().findFragmentByTag("BulletTextFragment") == null) {
                            BulletTextFragment bulletTextFragment = new BulletTextFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("arg_title", str);
                            bundle.putStringArrayList("arg_bullet_text_list", arrayList);
                            bulletTextFragment.setArguments(bundle);
                            q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, bulletTextFragment, "BulletTextFragment", 1);
                            q1VarBeginTransaction.d("BulletTextFragment");
                        } else {
                            activity.getSupportFragmentManager().popBackStack("BulletTextFragment", 0);
                        }
                        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                    }
                    return Unit.f87273a;
                }
            };
            if (title != null && bulletTextList != null) {
                function2.invoke(title, bulletTextList);
            }
            String str = this.n;
            in.swiggy.android.analytics.interfaces.a aVar = this.E0;
            aVar.d(aVar.t("go-guest-timeline", "share_help_clicked", str, 9999));
            return;
        }
        String str2 = this.n;
        if (str2 != null) {
            TrackingService trackingService = this.H;
            trackingService.getClass();
            in.swiggy.android.navigation.a aVar2 = trackingService.b;
            if (aVar2 == null) {
                Intrinsics.l("navigationContext");
                throw null;
            }
            FragmentActivity fragmentActivityRequireActivity = trackingService.f41206a.requireActivity();
            fragmentActivityRequireActivity.getClass();
            aVar2.h(fragmentActivityRequireActivity, str2, Boolean.FALSE);
        }
        TimelineResponseData timelineResponseData = this.P;
        if (timelineResponseData != null && (orderInfo = timelineResponseData.getOrderInfo()) != null) {
            orderType = orderInfo.getOrderType();
        }
        this.y.d(this.y.f(9999, in.swiggy.android.dash.timeline.c.c(orderType), "click-help", this.n, o()));
    }

    public final void t(String str) {
        OrderInfo orderInfo;
        if (str != null) {
            this.C0.setValue(str);
            if (!Intrinsics.e(this.o, "GUEST")) {
                TimelineResponseData timelineResponseData = this.P;
                this.y.d(this.y.f(9999, in.swiggy.android.dash.timeline.c.c((timelineResponseData == null || (orderInfo = timelineResponseData.getOrderInfo()) == null) ? null : orderInfo.getOrderType()), "click-call-de", this.n, o()));
            } else {
                String str2 = this.n;
                in.swiggy.android.analytics.interfaces.a aVar = this.E0;
                aVar.d(aVar.t("go-guest-timeline", "share_de_call_clicked", str2, 9999));
            }
        }
    }
}
