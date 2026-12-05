package in.swiggy.android.tejas.feature.irctc.transformer;

import com.swiggy.gandalf.widgets.v2.IRCTCHeader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c transformer;

    public d(c cVar) {
        this.transformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        IRCTCHeader iRCTCHeader = (IRCTCHeader) obj;
        iRCTCHeader.getClass();
        in.swiggy.android.tejas.feature.irctc.model.c cVar = (in.swiggy.android.tejas.feature.irctc.model.c) this.transformer.transform(iRCTCHeader);
        if (cVar != null) {
            return new in.swiggy.android.tejas.feature.irctc.model.d(cVar, cVar.getId());
        }
        return null;
    }
}
