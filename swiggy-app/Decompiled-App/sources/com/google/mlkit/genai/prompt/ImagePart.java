package com.google.mlkit.genai.prompt;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.facebook.appevents.c;
import com.google.android.gms.internal.mlkit_genai_prompt.zzik;
import com.google.android.gms.internal.mlkit_genai_prompt.zzim;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.LogCategory;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.io.a;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/google/mlkit/genai/prompt/ImagePart;", "Lcom/google/mlkit/genai/prompt/Part;", "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "uri", "Landroid/net/Uri;", "(Landroid/net/Uri;)V", "blob", "", "([B)V", "getBitmap", "()Landroid/graphics/Bitmap;", ComposeSessionReplayConstants.CSS.WIDTH, "", "getWidth", "()I", ComposeSessionReplayConstants.CSS.HEIGHT, "getHeight", "equals", "", "other", "", "hashCode", "component1", "copy", "toString", "", "Companion", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final /* data */ class ImagePart extends Part {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy zza = LazyKt.lazy(new Function0() { // from class: com.google.mlkit.genai.prompt.zze
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ImagePart.Companion companion = ImagePart.INSTANCE;
            return MlKitContext.getInstance().getApplicationContext();
        }
    });

    @NotNull
    private final Bitmap zzb;
    private final int zzc;
    private final int zzd;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/google/mlkit/genai/prompt/ImagePart$Companion;", "", "<init>", "()V", LogCategory.CONTEXT, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context$delegate", "Lkotlin/Lazy;", "bytesToBitmap", "Landroid/graphics/Bitmap;", "blob", "", "uriToBitmap", "uri", "Landroid/net/Uri;", "java.com.google.android.libraries.mlkit.granules.genai.prompt_mlkit_genai_prompt"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(@NonNull DefaultConstructorMarker defaultConstructorMarker) {
        }

        private Companion() {
            throw null;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ImagePart(@NonNull Uri uri) throws IOException, IllegalArgumentException {
        uri.getClass();
        Object f87262a = zza.getF87262a();
        f87262a.getClass();
        int i2 = zzim.zza;
        InputStream inputStreamZza = zzim.zza((Context) f87262a, uri, zzik.zza);
        if (inputStreamZza == null) {
            Objects.toString(uri);
            a.B("Failed to open InputStream for URI: ".concat(String.valueOf(uri)));
            throw null;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamZza);
            if (bitmapDecodeStream != null) {
                inputStreamZza.close();
                this(bitmapDecodeStream);
            } else {
                throw new IllegalArgumentException("Could not decode URI to bitmap: " + uri);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                c.j(inputStreamZza, th);
                throw th2;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bitmap getZzb() {
        return this.zzb;
    }

    @NotNull
    public final ImagePart copy(@NonNull Bitmap bitmap) {
        bitmap.getClass();
        return new ImagePart(bitmap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ImagePart.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        other.getClass();
        return this.zzb.sameAs(((ImagePart) other).zzb);
    }

    @NotNull
    public final Bitmap getBitmap() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: getHeight, reason: from getter */
    public final int getZzd() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: getWidth, reason: from getter */
    public final int getZzc() {
        return this.zzc;
    }

    public int hashCode() {
        Bitmap bitmap = this.zzb;
        int byteCount = bitmap.getByteCount() + ((bitmap.getHeight() + ((bitmap.getWidth() + 527) * 31)) * 31);
        Bitmap.Config config = bitmap.getConfig();
        return (byteCount * 31) + (config != null ? config.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ImagePart(bitmap=" + this.zzb + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePart(@NonNull Bitmap bitmap) {
        super(null);
        bitmap.getClass();
        this.zzb = bitmap;
        this.zzc = bitmap.getWidth();
        this.zzd = bitmap.getHeight();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ImagePart(@NonNull byte[] bArr) throws IllegalArgumentException {
        bArr.getClass();
        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
        if (bitmapDecodeByteArray != null) {
            this(bitmapDecodeByteArray);
        } else {
            com.google.gson.internal.c.t("Could not decode byte array to bitmap.");
            throw null;
        }
    }
}
