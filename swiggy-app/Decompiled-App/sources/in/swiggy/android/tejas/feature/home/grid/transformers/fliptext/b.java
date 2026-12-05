package in.swiggy.android.tejas.feature.home.grid.transformers.fliptext;

import com.swiggy.gandalf.widgets.v2.LotteCardInfo;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieProperties;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analytics;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public b(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.analytics = cVar;
        this.ctaTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RemoteLottieProperties remoteLottieProperties;
        RemoteLottieRepeatMode remoteLottieRepeatModeValueOf;
        boolean z;
        LotteCardInfo lotteCardInfo = (LotteCardInfo) obj;
        lotteCardInfo.getClass();
        if (lotteCardInfo.equals(new LotteCardInfo(null, null, null, null, null, null, null, false, null, null, 1023, null))) {
            return null;
        }
        RemoteLottieProperties remoteLottieProperties2 = new RemoteLottieProperties(-1, RemoteLottieRepeatMode.valueOf("LOTTE_REPEAT_MODE_RESTART"));
        LotteCardInfo.LotteStyle lotte_style = lotteCardInfo.getLotte_style();
        if (lotte_style == null) {
            lotte_style = new LotteCardInfo.LotteStyle(0L, null, null, 7, null);
        }
        if (lotte_style.equals(new LotteCardInfo.LotteStyle(0L, null, null, 7, null))) {
            remoteLottieProperties = remoteLottieProperties2;
        } else {
            int repeat_count = (int) lotte_style.getRepeat_count();
            if (repeat_count > 0) {
                repeat_count--;
            }
            LotteCardInfo.LotteRepeatMode repeat_mode = lotte_style.getRepeat_mode();
            repeat_mode.getClass();
            if (repeat_mode.getF26884a() == LotteCardInfo.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE.f26760a || ((z = repeat_mode instanceof LotteCardInfo.LotteRepeatMode.Unrecognized))) {
                remoteLottieRepeatModeValueOf = RemoteLottieRepeatMode.valueOf("LOTTE_REPEAT_MODE_RESTART");
            } else {
                remoteLottieRepeatModeValueOf = RemoteLottieRepeatMode.valueOf(z ? "UNRECOGNIZED" : repeat_mode.toString());
            }
            remoteLottieProperties = new RemoteLottieProperties(repeat_count, remoteLottieRepeatModeValueOf);
        }
        return new RemoteLottieItem(lotteCardInfo.getId(), lotteCardInfo.getLotte_url(), remoteLottieProperties, null, null, null, null, false, null, null, null, lotteCardInfo.getLotte_fallback(), null, null, null, null, null, null, null, null, 1046520, null);
    }
}
