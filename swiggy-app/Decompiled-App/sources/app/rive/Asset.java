package app.rive;

import app.rive.core.CloseOnce;
import app.rive.core.CommandQueue;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.e;
import defpackage.w;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u0015*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0015B7\b\u0004\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\b¢\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0010H\u0096\u0001J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0003\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lapp/rive/Asset;", "H", "Ljava/lang/AutoCloseable;", "handle", "riveWorker", "Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RiveWorker;", "ops", "Lapp/rive/AssetOps;", "(Ljava/lang/Object;Lapp/rive/core/CommandQueue;Lapp/rive/AssetOps;)V", "getHandle", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getRiveWorker", "()Lapp/rive/core/CommandQueue;", "close", "", CLConstants.CRED_SUB_TYPE_MANDATE_REGISTER, PayU3DS2Constants.KEY, "", "unregister", "Companion", "Lapp/rive/AudioAsset;", "Lapp/rive/FontAsset;", "Lapp/rive/ImageAsset;", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class Asset<H> implements AutoCloseable {
    private final /* synthetic */ CloseOnce $$delegate_0;
    private final H handle;

    @NotNull
    private final AssetOps<H, ? extends Asset<H>> ops;

    @NotNull
    private final CommandQueue riveWorker;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u000e\"\u0004\b\u0001\u0010\u0004\"\u000e\b\u0002\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00010\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00072\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0080@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lapp/rive/Asset$Companion;", "", "<init>", "()V", "H", "Lapp/rive/Asset;", "A", "Lapp/rive/AssetOps;", "ops", "Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RiveWorker;", "riveWorker", "", "bytes", "Lapp/rive/Result;", "fromBytes$kotlin_release", "(Lapp/rive/AssetOps;Lapp/rive/core/CommandQueue;[BLkotlin/coroutines/d;)Ljava/lang/Object;", "fromBytes", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [app.rive.AssetOps, app.rive.AssetOps<H, A extends app.rive.Asset<H>>, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v1, types: [app.rive.AssetOps] */
        /* JADX WARN: Type inference failed for: r5v10, types: [app.rive.AssetOps] */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v4, types: [app.rive.AssetOps] */
        /* JADX WARN: Type inference failed for: r5v6, types: [app.rive.AssetOps] */
        public final <H, A extends Asset<H>> Object fromBytes$kotlin_release(@NotNull final AssetOps<H, A> assetOps, @NotNull CommandQueue commandQueue, @NotNull byte[] bArr, @NotNull d<? super Result<? extends A>> dVar) {
            Asset$Companion$fromBytes$1 asset$Companion$fromBytes$1;
            if (dVar instanceof Asset$Companion$fromBytes$1) {
                asset$Companion$fromBytes$1 = (Asset$Companion$fromBytes$1) dVar;
                int i2 = asset$Companion$fromBytes$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    asset$Companion$fromBytes$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    asset$Companion$fromBytes$1 = new Asset$Companion$fromBytes$1(this, dVar);
                }
            } else {
                asset$Companion$fromBytes$1 = new Asset$Companion$fromBytes$1(this, dVar);
            }
            Object objDecode = asset$Companion$fromBytes$1.result;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = asset$Companion$fromBytes$1.label;
            try {
                if (i3 == 0) {
                    l.b(objDecode);
                    RiveLog.INSTANCE.getLogger().d(assetOps.getTag(), new Function0<String>() { // from class: app.rive.Asset$Companion$fromBytes$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return w.k("Decoding ", assetOps.getLabel());
                        }
                    });
                    commandQueue.acquire(assetOps.getTag());
                    asset$Companion$fromBytes$1.L$0 = assetOps;
                    asset$Companion$fromBytes$1.L$1 = commandQueue;
                    asset$Companion$fromBytes$1.label = 1;
                    objDecode = assetOps.decode(commandQueue, bArr, asset$Companion$fromBytes$1);
                    assetOps = assetOps;
                    if (objDecode == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i3 != 1) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    commandQueue = (CommandQueue) asset$Companion$fromBytes$1.L$1;
                    boolean z = (AssetOps<H, A>) ((AssetOps) asset$Companion$fromBytes$1.L$0);
                    l.b(objDecode);
                    assetOps = z;
                }
                return new Result.Success(((AssetOps) assetOps).construct(objDecode, commandQueue));
            } catch (CancellationException e2) {
                RiveLog.INSTANCE.getLogger().d(assetOps.getTag(), new Function0<String>() { // from class: app.rive.Asset$Companion$fromBytes$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return w.D("Decoding ", assetOps.getLabel(), " was cancelled.");
                    }
                });
                commandQueue.release(assetOps.getTag(), "Cancellation");
                throw e2;
            } catch (Exception e3) {
                RiveLog.INSTANCE.getLogger().e(assetOps.getTag(), e3, new Function0<String>() { // from class: app.rive.Asset$Companion$fromBytes$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return w.D("Failed to decode ", assetOps.getLabel(), CLConstants.DOT_SALT_DELIMETER);
                    }
                });
                commandQueue.release(assetOps.getTag(), "Decode error");
                return new Result.Error(e3);
            }
        }

        private Companion() {
        }
    }

    private Asset(final H h2, final CommandQueue commandQueue, final AssetOps<H, ? extends Asset<H>> assetOps) {
        this.handle = h2;
        this.riveWorker = commandQueue;
        this.ops = assetOps;
        this.$$delegate_0 = new CloseOnce(String.valueOf(h2), new Function0<Unit>() { // from class: app.rive.Asset.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m22invoke() {
                String tag = assetOps.getTag();
                final AssetOps<H, ? extends Asset<H>> assetOps2 = assetOps;
                final H h3 = h2;
                RiveLog.INSTANCE.getLogger().d(tag, new Function0<String>() { // from class: app.rive.Asset.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Deleting " + assetOps2.getLabel() + " with handle: " + h3;
                    }
                });
                assetOps.delete(commandQueue, h2);
                commandQueue.release(assetOps.getTag(), "Asset closed");
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m22invoke();
                return Unit.f87273a;
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.$$delegate_0.close();
    }

    public final H getHandle() {
        return this.handle;
    }

    @NotNull
    public final CommandQueue getRiveWorker() {
        return this.riveWorker;
    }

    public final void register(@NotNull final String key) {
        key.getClass();
        RiveLog.INSTANCE.getLogger().d(this.ops.getTag(), new Function0<String>(this) { // from class: app.rive.Asset.register.1
            final /* synthetic */ Asset<H> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String label = ((Asset) this.this$0).ops.getLabel();
                String str = key;
                H handle = this.this$0.getHandle();
                StringBuilder sbW = w.w("Registering ", label, " with key: ", str, " and handle: ");
                sbW.append(handle);
                return sbW.toString();
            }
        });
        this.ops.register(this.riveWorker, key, this.handle);
    }

    public final void unregister(@NotNull final String key) {
        key.getClass();
        RiveLog.INSTANCE.getLogger().d(this.ops.getTag(), new Function0<String>(this) { // from class: app.rive.Asset.unregister.1
            final /* synthetic */ Asset<H> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return w.n("Unregistering ", ((Asset) this.this$0).ops.getLabel(), " with key: ", key);
            }
        });
        this.ops.unregister(this.riveWorker, key);
    }

    public /* synthetic */ Asset(Object obj, CommandQueue commandQueue, AssetOps assetOps, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, commandQueue, assetOps);
    }
}
