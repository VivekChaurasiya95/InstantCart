package in.swiggy.android.tejas.dinersone.feature.dineout.gallery;

import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.gallery.transformer.GalleryEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.gallery.transformer.GalleryTransformer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\u0003\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/gallery/DineoutGalleryModule;", "", "Lin/swiggy/android/tejas/dinersone/feature/dineout/gallery/transformer/GalleryEntityTransformer;", "transformer", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Gallery;", "Lin/swiggy/android/tejas/commons/feature/dineout/gallery/model/GalleryEntity;", "provideGalleryEntityTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/gallery/transformer/GalleryEntityTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/gallery/transformer/GalleryTransformer;", "Lin/swiggy/android/tejas/commons/feature/dineout/gallery/model/Gallery;", "provideGalleryTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/gallery/transformer/GalleryTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface DineoutGalleryModule {
    @NotNull
    c provideGalleryEntityTransformer(@NotNull GalleryEntityTransformer transformer);

    @NotNull
    c provideGalleryTransformer(@NotNull GalleryTransformer transformer);
}
