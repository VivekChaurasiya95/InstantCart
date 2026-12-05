package in.swiggy.android.tejas.feature.listing;

import com.squareup.wire.AnyMessage;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final a entityFactoryBridge;

    public j(i iVar) {
        this.entityFactoryBridge = iVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AnyMessage anyMessage = (AnyMessage) obj;
        anyMessage.getClass();
        return ((i) this.entityFactoryBridge).transform(anyMessage);
    }
}
