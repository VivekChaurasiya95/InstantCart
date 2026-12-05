package in.swiggy.android.tejas.commons.home.model.multicreative;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/home/model/multicreative/MultiCreativeCard;", "", "<init>", "()V", EntityTileTextContainer.TITLE, "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subTitle", "getSubTitle", "setSubTitle", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "setCta", "(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "callOut", "Lin/swiggy/android/tejas/commons/home/model/multicreative/CallOut;", "getCallOut", "()Lin/swiggy/android/tejas/commons/home/model/multicreative/CallOut;", "setCallOut", "(Lin/swiggy/android/tejas/commons/home/model/multicreative/CallOut;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MultiCreativeCard {
    private CallOut callOut;
    private CTA cta;
    private String subTitle;
    private String title;

    public final CallOut getCallOut() {
        return this.callOut;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setCallOut(CallOut callOut) {
        this.callOut = callOut;
    }

    public final void setCta(CTA cta) {
        this.cta = cta;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
