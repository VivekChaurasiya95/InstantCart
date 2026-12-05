package in.swiggy.android.screenshotcapture.internal.capture;

import android.graphics.Bitmap;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.capture.WindowFrameGrabber", f = "WindowFrameGrabber.kt", l = {JPAKEParticipant.STATE_ROUND_3_CREATED, 86, 91, 95, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE}, m = "grab", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class WindowFrameGrabber$grab$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f63018a;
    public Bitmap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f63019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f63020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f63021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f63022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f63023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f63024h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f63025i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowFrameGrabber$grab$1(l lVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63024h = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63023g = obj;
        this.f63025i |= Integer.MIN_VALUE;
        return this.f63024h.b(null, 0, this);
    }
}
