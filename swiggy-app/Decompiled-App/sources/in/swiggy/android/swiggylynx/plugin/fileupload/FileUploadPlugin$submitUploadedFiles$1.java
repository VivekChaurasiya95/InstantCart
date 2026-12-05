package in.swiggy.android.swiggylynx.plugin.fileupload;

import com.google.android.gms.dynamite.f;
import in.swiggy.android.swiggylynx.plugin.fileupload.payload.FileUploadPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.feature.relayvendor.RequestContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.fileupload.FileUploadPlugin$submitUploadedFiles$1", f = "FileUploadPlugin.kt", l = {JPAKEParticipant.STATE_ROUND_3_CREATED}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FileUploadPlugin$submitUploadedFiles$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65314a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f65315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FileUploadPayload f65317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f65318f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUploadPlugin$submitUploadedFiles$1(b bVar, String str, SwiggyLynxWebView swiggyLynxWebView, FileUploadPayload fileUploadPayload, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f65315c = str;
        this.f65316d = swiggyLynxWebView;
        this.f65317e = fileUploadPayload;
        this.f65318f = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FileUploadPlugin$submitUploadedFiles$1(this.b, this.f65315c, this.f65316d, this.f65317e, this.f65318f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FileUploadPlugin$submitUploadedFiles$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65314a;
        String str = this.f65315c;
        b bVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            RequestContext requestContext = new RequestContext(f.Y(bVar.f65324d), str);
            e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            FileUploadPlugin$submitUploadedFiles$1$result$1 fileUploadPlugin$submitUploadedFiles$1$result$1 = new FileUploadPlugin$submitUploadedFiles$1$result$1(this.f65317e, this.b, this.f65318f, requestContext, null);
            this.f65314a = 1;
            obj = n.D(dVar, fileUploadPlugin$submitUploadedFiles$1$result$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SwiggyLynxWebView swiggyLynxWebView = this.f65316d;
        if (zBooleanValue) {
            bVar.getClass();
            str.getClass();
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
        } else {
            a aVar2 = b.Companion;
            bVar.getClass();
            com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(this.f65315c, 1, null, aVar3, aVar3.serializer());
        }
        return Unit.f87273a;
    }
}
