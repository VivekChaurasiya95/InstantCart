package in.swiggy.android.mvvm.viewmodels.address;

import android.app.DownloadManager;
import android.content.IntentFilter;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.address.VoiceDirectionsViewModel$downloadFileFromServer$1", f = "VoiceDirectionsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoiceDirectionsViewModel$downloadFileFromServer$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f58017a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceDirectionsViewModel$downloadFileFromServer$1(k kVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f58017a = kVar;
        this.b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoiceDirectionsViewModel$downloadFileFromServer$1(this.f58017a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoiceDirectionsViewModel$downloadFileFromServer$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        k kVar = this.f58017a;
        in.swiggy.android.controllerservices.impl.b bVarV3 = kVar.V3();
        String str = this.b;
        String str2 = kVar.r;
        in.swiggy.android.menupage.service.a aVar = new in.swiggy.android.menupage.service.a(kVar, 8);
        FragmentActivity fragmentActivity = bVarV3.f39082a;
        str2.getClass();
        bVarV3.f39084d.z(new in.swiggy.android.controllerservices.impl.a(0, aVar, bVarV3, str2));
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            request.setDescription(fragmentActivity.getString(m.sample_music_file));
            request.setTitle(fragmentActivity.getString(m.swiggy_voice_recording));
            request.setVisibleInDownloadsUi(false);
            request.setNotificationVisibility(2);
            request.setDestinationInExternalFilesDir(fragmentActivity, "/File", str2);
            Object systemService = fragmentActivity.getSystemService("download");
            systemService.getClass();
            ((DownloadManager) systemService).enqueue(request);
            androidx.compose.ui.graphics.b.n(fragmentActivity, bVarV3.f39085e, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), 2);
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            bVarV3.b.h("voice_direction_download_error", p0.i(new Pair("voice_directions_error", message)));
            w.l("k", e2.getCause());
        }
        return Unit.f87273a;
    }
}
