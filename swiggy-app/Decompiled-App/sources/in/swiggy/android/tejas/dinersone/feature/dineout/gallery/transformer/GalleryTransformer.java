package in.swiggy.android.tejas.dinersone.feature.dineout.gallery.transformer;

import com.swiggy.gandalf.widgets.v2.MediaCard;
import in.swiggy.android.tejas.commons.feature.dineout.gallery.model.Gallery;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardEntity;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/gallery/transformer/GalleryTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Gallery;", "Lin/swiggy/android/tejas/commons/feature/dineout/gallery/model/Gallery;", "Lcom/swiggy/gandalf/widgets/v2/MediaCard;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardEntity;", "mediaTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Gallery;)Lin/swiggy/android/tejas/commons/feature/dineout/gallery/model/Gallery;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GalleryTransformer implements c {

    @NotNull
    private final c mediaTransformer;

    public GalleryTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.mediaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public Gallery transform(@NotNull com.swiggy.gandalf.widgets.v2.Gallery t) {
        t.getClass();
        if (Intrinsics.e(t, new com.swiggy.gandalf.widgets.v2.Gallery(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        List<MediaCard> media_cards = t.getMedia_cards();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = media_cards.iterator();
        while (it.hasNext()) {
            MediaCardEntity mediaCardEntity = (MediaCardEntity) this.mediaTransformer.transform((MediaCard) it.next());
            MediaCardData data = mediaCardEntity != null ? mediaCardEntity.getData() : null;
            if (data != null) {
                arrayList.add(data);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Gallery(t.getTitle(), t.getDescription(), arrayList, t.getTheme());
    }
}
