package in.swiggy.android.screenshotcapture.internal.dataplatform;

import com.google.mlkit.vision.common.InputImage;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.dataplatform.ScreenshotMetadataApi", f = "ScreenshotMetadataApi.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888}, m = "send", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotMetadataApi$send$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f63080a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f63081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63082d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotMetadataApi$send$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63081c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f63082d |= Integer.MIN_VALUE;
        return this.f63081c.a(null, this);
    }
}
