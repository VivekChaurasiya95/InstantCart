package in.swiggy.android.screenshotcapture.internal.upload;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadClient", f = "ScreenshotUploadClient.kt", l = {ModuleDescriptor.MODULE_VERSION}, m = "fetchUploadUrls", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotUploadClient$fetchUploadUrls$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f63262a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f63263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63264d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotUploadClient$fetchUploadUrls$1(p pVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63263c = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f63264d |= Integer.MIN_VALUE;
        return p.a(this.f63263c, null, this);
    }
}
