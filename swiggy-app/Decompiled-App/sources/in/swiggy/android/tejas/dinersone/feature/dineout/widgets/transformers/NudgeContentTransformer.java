package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.TextContainer;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.Content;
import com.swiggy.presentation.dinersone.v1.ContentBlock;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.commons.widgets.model.NudgeContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeContentTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/Content;", "Lin/swiggy/android/tejas/commons/widgets/model/NudgeContent;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;", "mediaTransformer", "Lin/swiggy/android/tejas/commons/events/grid/transformers/ContainerStyleV2Transformer;", "contentStyleV2Transformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;Lin/swiggy/android/tejas/commons/events/grid/transformers/ContainerStyleV2Transformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/Content;)Lin/swiggy/android/tejas/commons/widgets/model/NudgeContent;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;", "Lin/swiggy/android/tejas/commons/events/grid/transformers/ContainerStyleV2Transformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NudgeContentTransformer implements c {

    @NotNull
    private final ContainerStyleV2Transformer contentStyleV2Transformer;

    @NotNull
    private final MediaTransformer mediaTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public NudgeContentTransformer(@NotNull g gVar, @NotNull MediaTransformer mediaTransformer, @NotNull ContainerStyleV2Transformer containerStyleV2Transformer) {
        gVar.getClass();
        mediaTransformer.getClass();
        containerStyleV2Transformer.getClass();
        this.textInfoV2Transformer = gVar;
        this.mediaTransformer = mediaTransformer;
        this.contentStyleV2Transformer = containerStyleV2Transformer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.swiggy.gandalf.widgets.v2.TextContainer] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public NudgeContent transform(@NotNull Content t) {
        TextInfo textInfo;
        TextInfo textInfo2;
        Media media;
        Media media2;
        TextInfo textInfo3;
        TextContainer text_container;
        ContainerStyle container_style;
        t.getClass();
        ?? Transform = 0;
        Transform = 0;
        if (Intrinsics.e(t, new Content(null, Transform, null, 7, null))) {
            return null;
        }
        g gVar = this.textInfoV2Transformer;
        ContentBlock content_block = t.getContent_block();
        if (content_block == null || (textInfo = content_block.getText()) == null) {
            textInfo = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(textInfo);
        g gVar2 = this.textInfoV2Transformer;
        ContentBlock content_block2 = t.getContent_block();
        if (content_block2 == null || (textInfo2 = content_block2.getSubtext()) == null) {
            textInfo2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar2.transform(textInfo2);
        MediaTransformer mediaTransformer = this.mediaTransformer;
        ContentBlock content_block3 = t.getContent_block();
        if (content_block3 == null || (media = content_block3.getIcon()) == null) {
            media = new Media(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media mediaTransform = mediaTransformer.transform(media);
        MediaTransformer mediaTransformer2 = this.mediaTransformer;
        ContentBlock content_block4 = t.getContent_block();
        if (content_block4 == null || (media2 = content_block4.getSubtext_icon()) == null) {
            media2 = new Media(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media mediaTransform2 = mediaTransformer2.transform(media2);
        ContentBlock content_block5 = t.getContent_block();
        if (content_block5 != null && (container_style = content_block5.getContainer_style()) != null) {
            Transform = this.contentStyleV2Transformer.transform(container_style);
        }
        ?? r10 = Transform;
        ContentBlock content_block6 = t.getContent_block();
        boolean text_icon_separator = content_block6 != null ? content_block6.getText_icon_separator() : false;
        g gVar3 = this.textInfoV2Transformer;
        ContentBlock content_block7 = t.getContent_block();
        if (content_block7 == null || (text_container = content_block7.getText_container()) == null || (textInfo3 = text_container.getText()) == null) {
            textInfo3 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        return new NudgeContent(textInfoV2Transform, textInfoV2Transform2, mediaTransform, mediaTransform2, r10, text_icon_separator, gVar3.transform(textInfo3));
    }
}
