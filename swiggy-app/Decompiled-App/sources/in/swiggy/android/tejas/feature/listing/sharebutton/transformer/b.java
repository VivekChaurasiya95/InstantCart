package in.swiggy.android.tejas.feature.listing.sharebutton.transformer;

import com.swiggy.gandalf.widgets.v2.ShareButton;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final c shareButtonItemTransformer;

    public b(c cVar) {
        this.shareButtonItemTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ShareButton shareButton = (ShareButton) obj;
        shareButton.getClass();
        return new in.swiggy.android.tejas.feature.listing.sharebutton.model.a(this.shareButtonItemTransformer.transform(shareButton));
    }
}
