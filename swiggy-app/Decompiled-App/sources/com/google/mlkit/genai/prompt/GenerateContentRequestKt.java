package com.google.mlkit.genai.prompt;

import androidx.annotation.NonNull;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/google/mlkit/genai/prompt/TextPart;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lkotlin/Function1;", "Lcom/google/mlkit/genai/prompt/GenerateContentRequest$Builder;", "", "init", "Lcom/google/mlkit/genai/prompt/GenerateContentRequest;", "generateContentRequest", "(Lcom/google/mlkit/genai/prompt/TextPart;Lkotlin/jvm/functions/Function1;)Lcom/google/mlkit/genai/prompt/GenerateContentRequest;", "Lcom/google/mlkit/genai/prompt/ImagePart;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "(Lcom/google/mlkit/genai/prompt/ImagePart;Lcom/google/mlkit/genai/prompt/TextPart;Lkotlin/jvm/functions/Function1;)Lcom/google/mlkit/genai/prompt/GenerateContentRequest;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GenerateContentRequestKt {
    @NotNull
    public static final GenerateContentRequest generateContentRequest(@NonNull ImagePart imagePart, @NonNull TextPart textPart, @NonNull Function1<? super GenerateContentRequest.Builder, Unit> function1) {
        imagePart.getClass();
        textPart.getClass();
        function1.getClass();
        GenerateContentRequest.Builder builder = GenerateContentRequest.INSTANCE.builder(imagePart, textPart);
        function1.invoke(builder);
        return builder.build();
    }

    @NotNull
    public static final GenerateContentRequest generateContentRequest(@NonNull TextPart textPart, @NonNull Function1<? super GenerateContentRequest.Builder, Unit> function1) {
        textPart.getClass();
        function1.getClass();
        GenerateContentRequest.Builder builder = GenerateContentRequest.INSTANCE.builder(textPart);
        function1.invoke(builder);
        return builder.build();
    }
}
