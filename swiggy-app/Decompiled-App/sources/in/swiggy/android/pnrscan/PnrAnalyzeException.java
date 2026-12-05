package in.swiggy.android.pnrscan;

import java.io.IOException;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/pnrscan/PnrAnalyzeException;", "Ljava/io/IOException;", "Network", "Api", "Lin/swiggy/android/pnrscan/PnrAnalyzeException$Api;", "Lin/swiggy/android/pnrscan/PnrAnalyzeException$Network;", "pnr-scan"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class PnrAnalyzeException extends IOException {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/pnrscan/PnrAnalyzeException$Api;", "Lin/swiggy/android/pnrscan/PnrAnalyzeException;", "pnr-scan"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Api extends PnrAnalyzeException {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/pnrscan/PnrAnalyzeException$Network;", "Lin/swiggy/android/pnrscan/PnrAnalyzeException;", "pnr-scan"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Network extends PnrAnalyzeException {
    }
}
