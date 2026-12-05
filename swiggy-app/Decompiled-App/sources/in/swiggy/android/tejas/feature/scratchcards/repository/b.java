package in.swiggy.android.tejas.feature.scratchcards.repository;

import com.swiggy.discountgateway.reward.v1.AssignRewardOffersResponse;
import defpackage.e;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.scratchcards.api.IRewardOfferApi;
import in.swiggy.android.tejas.feature.scratchcards.d;
import in.swiggy.android.tejas.feature.scratchcards.model.e0;
import in.swiggy.android.tejas.r;
import java.util.concurrent.CancellationException;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(0);
    private static final int MAX_RETRIES = 3;

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    @NotNull
    private final c assignRewardOfferTransformer;

    @NotNull
    private final IRewardOfferApi rewardsApi;

    @NotNull
    private final c unlockRewardOfferTransformer;

    public b(IRewardOfferApi iRewardOfferApi, in.swiggy.android.commons.utils.a aVar, d dVar, in.swiggy.android.tejas.feature.scratchcards.b bVar) {
        iRewardOfferApi.getClass();
        this.rewardsApi = iRewardOfferApi;
        this.appBuildDetails = aVar;
        this.unlockRewardOfferTransformer = dVar;
        this.assignRewardOfferTransformer = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) throws Exception {
        RewardOfferRepository$assignReward$1 rewardOfferRepository$assignReward$1;
        if (continuationImpl instanceof RewardOfferRepository$assignReward$1) {
            rewardOfferRepository$assignReward$1 = (RewardOfferRepository$assignReward$1) continuationImpl;
            int i2 = rewardOfferRepository$assignReward$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rewardOfferRepository$assignReward$1.label = i2 - Integer.MIN_VALUE;
            } else {
                rewardOfferRepository$assignReward$1 = new RewardOfferRepository$assignReward$1(this, continuationImpl);
            }
        } else {
            rewardOfferRepository$assignReward$1 = new RewardOfferRepository$assignReward$1(this, continuationImpl);
        }
        Object objM = rewardOfferRepository$assignReward$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = rewardOfferRepository$assignReward$1.label;
        try {
            if (i3 == 0) {
                l.b(objM);
                e0 e0Var = new e0(z.c(str));
                boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
                IRewardOfferApi iRewardOfferApi = this.rewardsApi;
                g<Response<AssignRewardOffersResponse>> gVarAssignRewardOffer = zG ? iRewardOfferApi.assignRewardOffer(e0Var) : iRewardOfferApi.assignRewardOfferJson(e0Var);
                rewardOfferRepository$assignReward$1.L$0 = null;
                rewardOfferRepository$assignReward$1.L$1 = null;
                rewardOfferRepository$assignReward$1.label = 1;
                objM = i.m(gVarAssignRewardOffer, rewardOfferRepository$assignReward$1);
                if (objM == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objM);
            }
            Response response = (Response) objM;
            return response != null ? r.INSTANCE.c(response, this.assignRewardOfferTransformer) : new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), null, null, 30);
        } catch (Exception e2) {
            if (e2 instanceof CancellationException) {
                throw e2;
            }
            return new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c A[Catch: Exception -> 0x0036, TRY_ENTER, TryCatch #0 {Exception -> 0x0036, blocks: (B:12:0x0032, B:29:0x0074, B:21:0x0050, B:24:0x005c, B:26:0x0065, B:25:0x0061, B:31:0x0078, B:33:0x007e), top: B:43:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[Catch: Exception -> 0x0036, TryCatch #0 {Exception -> 0x0036, blocks: (B:12:0x0032, B:29:0x0074, B:21:0x0050, B:24:0x005c, B:26:0x0065, B:25:0x0061, B:31:0x0078, B:33:0x007e), top: B:43:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[Catch: Exception -> 0x0036, TryCatch #0 {Exception -> 0x0036, blocks: (B:12:0x0032, B:29:0x0074, B:21:0x0050, B:24:0x005c, B:26:0x0065, B:25:0x0061, B:31:0x0078, B:33:0x007e), top: B:43:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0071 -> B:29:0x0074). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(java.lang.String r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof in.swiggy.android.tejas.feature.scratchcards.repository.RewardOfferRepository$unlockReward$1
            if (r0 == 0) goto L13
            r0 = r12
            in.swiggy.android.tejas.feature.scratchcards.repository.RewardOfferRepository$unlockReward$1 r0 = (in.swiggy.android.tejas.feature.scratchcards.repository.RewardOfferRepository$unlockReward$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            in.swiggy.android.tejas.feature.scratchcards.repository.RewardOfferRepository$unlockReward$1 r0 = new in.swiggy.android.tejas.feature.scratchcards.repository.RewardOfferRepository$unlockReward$1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 30
            r4 = 7
            r5 = 0
            r6 = 3
            r7 = 1
            if (r2 == 0) goto L3e
            if (r2 != r7) goto L38
            int r11 = r0.I$0
            java.lang.Object r2 = r0.L$1
            in.swiggy.android.tejas.feature.scratchcards.model.e0 r2 = (in.swiggy.android.tejas.feature.scratchcards.model.e0) r2
            java.lang.Object r8 = r0.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.l.b(r12)     // Catch: java.lang.Exception -> L36
            goto L74
        L36:
            r12 = move-exception
            goto L87
        L38:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r10)
            return r5
        L3e:
            kotlin.l.b(r12)
            in.swiggy.android.tejas.feature.scratchcards.model.e0 r12 = new in.swiggy.android.tejas.feature.scratchcards.model.e0
            java.util.List r11 = kotlin.collections.z.c(r11)
            r12.<init>(r11)
            r11 = 0
            r2 = r12
        L4c:
            if (r11 >= r6) goto L99
            int r11 = r11 + 1
            in.swiggy.android.commons.utils.a r12 = r10.appBuildDetails     // Catch: java.lang.Exception -> L36
            in.swiggy.android.dependencyconfig.d r12 = (in.swiggy.android.dependencyconfig.d) r12     // Catch: java.lang.Exception -> L36
            boolean r12 = r12.g()     // Catch: java.lang.Exception -> L36
            in.swiggy.android.tejas.feature.scratchcards.api.IRewardOfferApi r8 = r10.rewardsApi
            if (r12 == 0) goto L61
            kotlinx.coroutines.flow.g r12 = r8.unlockRewardOffer(r2)     // Catch: java.lang.Exception -> L36
            goto L65
        L61:
            kotlinx.coroutines.flow.g r12 = r8.unlockRewardOfferJson(r2)     // Catch: java.lang.Exception -> L36
        L65:
            r0.L$0 = r5     // Catch: java.lang.Exception -> L36
            r0.L$1 = r2     // Catch: java.lang.Exception -> L36
            r0.I$0 = r11     // Catch: java.lang.Exception -> L36
            r0.label = r7     // Catch: java.lang.Exception -> L36
            java.lang.Object r12 = kotlinx.coroutines.flow.i.m(r12, r0)     // Catch: java.lang.Exception -> L36
            if (r12 != r1) goto L74
            return r1
        L74:
            retrofit2.Response r12 = (retrofit2.Response) r12     // Catch: java.lang.Exception -> L36
            if (r12 == 0) goto L4c
            boolean r8 = r12.isSuccessful()     // Catch: java.lang.Exception -> L36
            if (r8 != r7) goto L4c
            in.swiggy.android.tejas.r r8 = in.swiggy.android.tejas.r.INSTANCE     // Catch: java.lang.Exception -> L36
            in.swiggy.android.tejas.commons.transformers.c r9 = r10.unlockRewardOfferTransformer     // Catch: java.lang.Exception -> L36
            in.swiggy.android.tejas.f r10 = r8.c(r12, r9)     // Catch: java.lang.Exception -> L36
            return r10
        L87:
            boolean r8 = r12 instanceof java.util.concurrent.CancellationException
            if (r8 != 0) goto L98
            if (r11 != r6) goto L4c
            in.swiggy.android.tejas.g r10 = new in.swiggy.android.tejas.g
            in.swiggy.android.tejas.commons.error.g r11 = new in.swiggy.android.tejas.commons.error.g
            r11.<init>(r4, r5, r5, r5)
            r10.<init>(r11, r5, r5, r3)
            return r10
        L98:
            throw r12
        L99:
            in.swiggy.android.tejas.g r10 = new in.swiggy.android.tejas.g
            in.swiggy.android.tejas.commons.error.g r11 = new in.swiggy.android.tejas.commons.error.g
            r11.<init>(r4, r5, r5, r5)
            r10.<init>(r11, r5, r5, r3)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.tejas.feature.scratchcards.repository.b.b(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
