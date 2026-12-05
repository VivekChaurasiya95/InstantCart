package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin;

import android.app.DownloadManager;
import android.net.Uri;
import android.os.Environment;
import android.webkit.URLUtil;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.SwiggyLynxCorePlugin$startDownload$1", f = "SwiggyLynxCorePlugin.kt", l = {2272}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SwiggyLynxCorePlugin$startDownload$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65706a;
    public final /* synthetic */ DownloadFilePayload b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f65707c;

    /* JADX INFO: renamed from: in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.SwiggyLynxCorePlugin$startDownload$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.SwiggyLynxCorePlugin$startDownload$1$1", f = "SwiggyLynxCorePlugin.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)J"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Long>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DownloadFilePayload f65708a;
        public final /* synthetic */ i b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DownloadFilePayload downloadFilePayload, i iVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f65708a = downloadFilePayload;
            this.b = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f65708a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            DownloadFilePayload downloadFilePayload = this.f65708a;
            String str = downloadFilePayload.f65696a;
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            String strGuessFileName = downloadFilePayload.b;
            if (strGuessFileName == null) {
                strGuessFileName = URLUtil.guessFileName(str, null, null);
            }
            request.setTitle(strGuessFileName);
            request.setDescription("Downloading " + strGuessFileName);
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, strGuessFileName);
            boolean z = downloadFilePayload.f65697c;
            i iVar = this.b;
            if (z) {
                request.addRequestHeader("tid", ((in.swiggy.android.repositories.saveablecontexts.f) iVar.f65762i).K());
            }
            Object systemService = iVar.f65759f.getSystemService("download");
            systemService.getClass();
            return new Long(((DownloadManager) systemService).enqueue(request));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyLynxCorePlugin$startDownload$1(DownloadFilePayload downloadFilePayload, i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = downloadFilePayload;
        this.f65707c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SwiggyLynxCorePlugin$startDownload$1(this.b, this.f65707c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SwiggyLynxCorePlugin$startDownload$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65706a;
        try {
            if (i2 == 0) {
                l.b(obj);
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f65707c, null);
                this.f65706a = 1;
                if (n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
        } catch (Exception e2) {
            w.l("SwiggyLynxCorePlugin", e2);
        }
        return Unit.f87273a;
    }
}
