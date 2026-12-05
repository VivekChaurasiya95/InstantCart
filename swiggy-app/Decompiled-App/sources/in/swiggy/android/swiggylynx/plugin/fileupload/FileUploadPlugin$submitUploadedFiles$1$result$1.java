package in.swiggy.android.swiggylynx.plugin.fileupload;

import defpackage.e;
import in.swiggy.android.swiggylynx.plugin.fileupload.payload.FileUploadPayload;
import in.swiggy.android.tejas.feature.relayvendor.RelayVendorRequest;
import in.swiggy.android.tejas.feature.relayvendor.RelayVerificationOrderRequest;
import in.swiggy.android.tejas.feature.relayvendor.RequestContext;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.fileupload.FileUploadPlugin$submitUploadedFiles$1$result$1", f = "FileUploadPlugin.kt", l = {62, 71}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
final class FileUploadPlugin$submitUploadedFiles$1$result$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65319a;
    public final /* synthetic */ FileUploadPayload b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f65320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f65321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RequestContext f65322e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUploadPlugin$submitUploadedFiles$1$result$1(FileUploadPayload fileUploadPayload, b bVar, String str, RequestContext requestContext, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fileUploadPayload;
        this.f65320c = bVar;
        this.f65321d = str;
        this.f65322e = requestContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FileUploadPlugin$submitUploadedFiles$1$result$1(this.b, this.f65320c, this.f65321d, this.f65322e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FileUploadPlugin$submitUploadedFiles$1$result$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r8 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
    
        if (r8 == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65319a;
        if (i2 == 0) {
            l.b(obj);
            FileUploadPayload fileUploadPayload = this.b;
            Map map = fileUploadPayload.f65328a;
            List list = fileUploadPayload.b;
            boolean zE = Intrinsics.e(map.get("flow"), "LPG");
            RequestContext requestContext = this.f65322e;
            String str = this.f65321d;
            b bVar = this.f65320c;
            if (zE) {
                in.swiggy.android.tejas.feature.relayvendor.repository.b bVar2 = (in.swiggy.android.tejas.feature.relayvendor.repository.b) bVar.b.get();
                RelayVerificationOrderRequest relayVerificationOrderRequest = new RelayVerificationOrderRequest(str, requestContext, list, "DOCUMENT_TYPE_ID_CARD");
                this.f65319a = 1;
                obj = bVar2.b(relayVerificationOrderRequest, this);
            } else {
                in.swiggy.android.tejas.feature.relayvendor.repository.b bVar3 = (in.swiggy.android.tejas.feature.relayvendor.repository.b) bVar.b.get();
                RelayVendorRequest relayVendorRequest = new RelayVendorRequest(str, requestContext, list);
                this.f65319a = 2;
                obj = bVar3.a(relayVendorRequest, this);
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
        } else {
            if (i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
