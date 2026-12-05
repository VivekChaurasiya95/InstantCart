package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", f = "WindowRecomposer.android.kt", l = {119, 121}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/h;", "", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 1, 0})
final class WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.channels.a f7973a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f7974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f7975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Uri f7976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b3 f7977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.b f7978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f7979h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(ContentResolver contentResolver, Uri uri, b3 b3Var, kotlinx.coroutines.channels.b bVar, Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f7975d = contentResolver;
        this.f7976e = uri;
        this.f7977f = b3Var;
        this.f7978g = bVar;
        this.f7979h = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 = new WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(this.f7975d, this.f7976e, this.f7977f, this.f7978g, this.f7979h, dVar);
        windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1.f7974c = obj;
        return windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0043, B:22:0x0054, B:24:0x005c, B:14:0x002b, B:17:0x003c), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0081  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
    
        if (r6.emit(r7, r10) == r0) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.h hVar;
        kotlinx.coroutines.channels.a aVar;
        kotlinx.coroutines.flow.h hVar2;
        kotlinx.coroutines.channels.a aVar2;
        Object objB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        b3 b3Var = this.f7977f;
        ContentResolver contentResolver = this.f7975d;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                hVar = (kotlinx.coroutines.flow.h) this.f7974c;
                contentResolver.registerContentObserver(this.f7976e, false, b3Var);
                aVar = new kotlinx.coroutines.channels.a(this.f7978g);
                this.f7974c = hVar;
                this.f7973a = aVar;
                this.b = 1;
                objB = aVar.b(this);
                if (objB == coroutineSingletons) {
                    kotlinx.coroutines.channels.a aVar3 = aVar;
                    hVar2 = hVar;
                    obj = objB;
                    aVar2 = aVar3;
                    if (!((Boolean) obj).booleanValue()) {
                        contentResolver.unregisterContentObserver(b3Var);
                        return Unit.f87273a;
                    }
                    aVar2.c();
                    Context context = this.f7979h;
                    androidx.collection.p0 p0Var = c3.f8011a;
                    Float f2 = new Float(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f));
                    this.f7974c = hVar2;
                    this.f7973a = aVar2;
                    this.b = 2;
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                aVar2 = this.f7973a;
                hVar2 = (kotlinx.coroutines.flow.h) this.f7974c;
                kotlin.l.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    contentResolver.unregisterContentObserver(b3Var);
                    return Unit.f87273a;
                }
                aVar2.c();
                Context context2 = this.f7979h;
                androidx.collection.p0 p0Var2 = c3.f8011a;
                Float f3 = new Float(Settings.Global.getFloat(context2.getContentResolver(), "animator_duration_scale", 1.0f));
                this.f7974c = hVar2;
                this.f7973a = aVar2;
                this.b = 2;
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar2 = this.f7973a;
                hVar2 = (kotlinx.coroutines.flow.h) this.f7974c;
                kotlin.l.b(obj);
            }
            hVar = hVar2;
            aVar = aVar2;
            this.f7974c = hVar;
            this.f7973a = aVar;
            this.b = 1;
            objB = aVar.b(this);
            if (objB == coroutineSingletons) {
                kotlinx.coroutines.channels.a aVar4 = aVar;
                hVar2 = hVar;
                obj = objB;
                aVar2 = aVar4;
                if (!((Boolean) obj).booleanValue()) {
                    contentResolver.unregisterContentObserver(b3Var);
                    return Unit.f87273a;
                }
                aVar2.c();
                Context context3 = this.f7979h;
                androidx.collection.p0 p0Var3 = c3.f8011a;
                Float f4 = new Float(Settings.Global.getFloat(context3.getContentResolver(), "animator_duration_scale", 1.0f));
                this.f7974c = hVar2;
                this.f7973a = aVar2;
                this.b = 2;
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            contentResolver.unregisterContentObserver(b3Var);
            throw th;
        }
    }
}
