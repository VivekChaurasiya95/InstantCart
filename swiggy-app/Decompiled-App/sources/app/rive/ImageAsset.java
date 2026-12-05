package app.rive;

import app.rive.core.CommandQueue;
import app.rive.core.ImageHandle;
import com.google.firebase.messaging.Constants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lapp/rive/ImageAsset;", "Lapp/rive/Asset;", "Lapp/rive/core/ImageHandle;", "handle", "worker", "Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RiveWorker;", "(JLapp/rive/core/CommandQueue;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Companion", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImageAsset extends Asset<ImageHandle> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String tag = "Rive/Image";

    @NotNull
    private static final String label = CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ*\u0010\u0010\u001a\u00020\u00022\n\u0010\u000e\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\n\u001a\u00020\tH\u0096@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\rJ&\u0010\u0015\u001a\u00020\u00122\n\u0010\u000e\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0011\u001a\u00020\u0002H\u0016ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014J.\u0010\u001a\u001a\u00020\u00122\n\u0010\u000e\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0002H\u0016ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\u00020\u00122\n\u0010\u000e\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ&\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\n\u0010\u000e\u001a\u00060\u0006j\u0002`\u0007H\u0016ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\u00020\u00168\u0016X\u0096D¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u00168\u0016X\u0096D¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006&"}, d2 = {"Lapp/rive/ImageAsset$Companion;", "Lapp/rive/AssetOps;", "Lapp/rive/core/ImageHandle;", "Lapp/rive/ImageAsset;", "<init>", "()V", "Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RiveWorker;", "riveWorker", "", "bytes", "Lapp/rive/Result;", "fromBytes", "(Lapp/rive/core/CommandQueue;[BLkotlin/coroutines/d;)Ljava/lang/Object;", "worker", "decode-Gs2_IdU", "decode", "handle", "", "delete-QieQ09U", "(Lapp/rive/core/CommandQueue;J)V", "delete", "", PayU3DS2Constants.KEY, "register-jp8Sumo", "(Lapp/rive/core/CommandQueue;Ljava/lang/String;J)V", CLConstants.CRED_SUB_TYPE_MANDATE_REGISTER, "unregister", "(Lapp/rive/core/CommandQueue;Ljava/lang/String;)V", "construct-adYM1ho", "(JLapp/rive/core/CommandQueue;)Lapp/rive/ImageAsset;", "construct", "tag", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", Constants.ScionAnalytics.PARAM_LABEL, "getLabel", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion implements AssetOps<ImageHandle, ImageAsset> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // app.rive.AssetOps
        public /* bridge */ /* synthetic */ Asset construct(ImageHandle imageHandle, CommandQueue commandQueue) {
            return m32constructadYM1ho(imageHandle.m213unboximpl(), commandQueue);
        }

        @NotNull
        /* JADX INFO: renamed from: construct-adYM1ho, reason: not valid java name */
        public ImageAsset m32constructadYM1ho(long handle, @NotNull CommandQueue worker) {
            worker.getClass();
            return new ImageAsset(handle, worker, null);
        }

        @Override // app.rive.AssetOps
        /* JADX INFO: renamed from: decode-Gs2_IdU, reason: not valid java name and merged with bridge method [inline-methods] */
        public Object decode(@NotNull CommandQueue commandQueue, @NotNull byte[] bArr, @NotNull d<? super ImageHandle> dVar) {
            return commandQueue.m135decodeImagef0BlWSU(bArr, dVar);
        }

        @Override // app.rive.AssetOps
        public /* bridge */ /* synthetic */ void delete(CommandQueue commandQueue, ImageHandle imageHandle) {
            m34deleteQieQ09U(commandQueue, imageHandle.m213unboximpl());
        }

        /* JADX INFO: renamed from: delete-QieQ09U, reason: not valid java name */
        public void m34deleteQieQ09U(@NotNull CommandQueue worker, long handle) {
            worker.getClass();
            worker.m140deleteImageJwfOFvA(handle);
        }

        public final Object fromBytes(@NotNull CommandQueue commandQueue, @NotNull byte[] bArr, @NotNull d<? super Result<ImageAsset>> dVar) {
            return Asset.INSTANCE.fromBytes$kotlin_release(this, commandQueue, bArr, dVar);
        }

        @Override // app.rive.AssetOps
        @NotNull
        public String getLabel() {
            return ImageAsset.label;
        }

        @Override // app.rive.AssetOps
        @NotNull
        public String getTag() {
            return ImageAsset.tag;
        }

        @Override // app.rive.AssetOps
        public /* bridge */ /* synthetic */ void register(CommandQueue commandQueue, String str, ImageHandle imageHandle) {
            m35registerjp8Sumo(commandQueue, str, imageHandle.m213unboximpl());
        }

        /* JADX INFO: renamed from: register-jp8Sumo, reason: not valid java name */
        public void m35registerjp8Sumo(@NotNull CommandQueue worker, @NotNull String key, long handle) {
            worker.getClass();
            key.getClass();
            worker.m166registerImageQieQ09U(key, handle);
        }

        @Override // app.rive.AssetOps
        public void unregister(@NotNull CommandQueue worker, @NotNull String key) {
            worker.getClass();
            key.getClass();
            worker.unregisterImage(key);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ImageAsset(long j2, CommandQueue commandQueue) {
        super(ImageHandle.m207boximpl(j2), commandQueue, INSTANCE, null);
        commandQueue.getClass();
    }

    public /* synthetic */ ImageAsset(long j2, CommandQueue commandQueue, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, commandQueue);
    }
}
