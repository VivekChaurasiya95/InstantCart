package in.swiggy.android.pnrscan;

import android.content.Context;
import android.graphics.Bitmap;
import com.google.mlkit.common.MlKit;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.pnrscan_kit.PnrScanSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.pnrscan.IrctcPnrScanHalfSheetFragment$runPipeline$1", f = "IrctcPnrScanHalfSheetFragment.kt", l = {253, 281}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IrctcPnrScanHalfSheetFragment$runPipeline$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f62174a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.pnrscan_kit.o f62175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IrctcPnrScanHalfSheetFragment f62176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f62177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PnrScanSource f62178f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IrctcPnrScanHalfSheetFragment$runPipeline$1(in.swiggy.android.pnrscan_kit.o oVar, IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment, Bitmap bitmap, PnrScanSource pnrScanSource, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62175c = oVar;
        this.f62176d = irctcPnrScanHalfSheetFragment;
        this.f62177e = bitmap;
        this.f62178f = pnrScanSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IrctcPnrScanHalfSheetFragment$runPipeline$1(this.f62175c, this.f62176d, this.f62177e, this.f62178f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IrctcPnrScanHalfSheetFragment$runPipeline$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0197  */
    /* JADX WARN: Code duplicated, block: B:101:0x0198  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:130:0x0246  */
    /* JADX WARN: Code duplicated, block: B:138:0x025f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0286  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x015a, code lost:
    
        if (r14 == r1) goto L82;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        String str2;
        IrctcPnrScanHalfSheetFragment$runPipeline$1 irctcPnrScanHalfSheetFragment$runPipeline$1;
        in.swiggy.android.pnrscan.network.d dVarM;
        Iterator it;
        List listE0;
        String strM;
        Exception exc;
        PnrAnalyzeException.Network network;
        PnrAnalyzeException.Api api;
        in.swiggy.android.pnrscan_kit.a aVarD1;
        in.swiggy.android.pnrscan_kit.a aVarD2;
        in.swiggy.android.pnrscan_kit.a aVarD3;
        in.swiggy.android.pnrscan_kit.a aVarD4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        boolean z = true;
        String str3 = null;
        try {
            try {
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    if (!this.f62175c.f62245a.f62234a) {
                        str2 = null;
                        if (str2 != null && this.f62175c.b.f62232a) {
                            try {
                                in.swiggy.android.pnrscan_kit.b bVarE1 = this.f62176d.E1();
                                if (bVarE1 == null || (dVarM = bVarE1.M()) == null) {
                                    irctcPnrScanHalfSheetFragment$runPipeline$1 = this;
                                    in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "LLM Pnr: " + str3);
                                    aVarD3 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                                    if (aVarD3 != null) {
                                        if (str3 != null) {
                                            z = false;
                                        }
                                        aVarD3.d(z);
                                    }
                                    if (str3 != null) {
                                        aVarD4 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                                        if (aVarD4 != null) {
                                            in.swiggy.android.pnrscan_kit.a.c(aVarD4, "irctc_pnr_scan_success", str3, 4);
                                        }
                                        str2 = str3;
                                    }
                                } else {
                                    Bitmap bitmap = this.f62177e;
                                    in.swiggy.android.pnrscan_kit.o oVar = this.f62175c;
                                    int i3 = oVar.f62247d;
                                    long j2 = oVar.b.b;
                                    e eVar = new e(this.f62176d);
                                    this.f62174a = str2;
                                    this.b = 2;
                                    irctcPnrScanHalfSheetFragment$runPipeline$1 = this;
                                    try {
                                        obj = dVarM.a(bitmap, i3, j2, eVar, irctcPnrScanHalfSheetFragment$runPipeline$1);
                                    } catch (PnrAnalyzeException.Api e2) {
                                        e = e2;
                                        api = e;
                                    } catch (PnrAnalyzeException.Network e3) {
                                        e = e3;
                                        network = e;
                                        in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "LLM network failure: " + network.getMessage());
                                        aVarD2 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                                        if (aVarD2 != null) {
                                            in.swiggy.android.pnrscan_kit.a.c(aVarD2, "irctc_pnr_llm_fallback", LoggingConstants.FAILURE, 4);
                                        }
                                        irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(t.f62222f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
                                        return Unit.f87273a;
                                    } catch (Exception e4) {
                                        e = e4;
                                        exc = e;
                                        in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "LLM fallback failed: " + exc.getMessage());
                                        aVarD1 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                                        if (aVarD1 != null) {
                                            in.swiggy.android.pnrscan_kit.a.c(aVarD1, "irctc_pnr_llm_fallback", LoggingConstants.FAILURE, 4);
                                        }
                                        irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(l.f62201f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
                                        return Unit.f87273a;
                                    }
                                }
                            } catch (PnrAnalyzeException.Api e5) {
                                e = e5;
                                irctcPnrScanHalfSheetFragment$runPipeline$1 = this;
                                api = e;
                            } catch (PnrAnalyzeException.Network e6) {
                                e = e6;
                                irctcPnrScanHalfSheetFragment$runPipeline$1 = this;
                                network = e;
                                in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "LLM network failure: " + network.getMessage());
                                aVarD2 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                                if (aVarD2 != null) {
                                    in.swiggy.android.pnrscan_kit.a.c(aVarD2, "irctc_pnr_llm_fallback", LoggingConstants.FAILURE, 4);
                                }
                                irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(t.f62222f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
                                return Unit.f87273a;
                            } catch (Exception e7) {
                                e = e7;
                                irctcPnrScanHalfSheetFragment$runPipeline$1 = this;
                                exc = e;
                                in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "LLM fallback failed: " + exc.getMessage());
                                aVarD1 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                                if (aVarD1 != null) {
                                    in.swiggy.android.pnrscan_kit.a.c(aVarD1, "irctc_pnr_llm_fallback", LoggingConstants.FAILURE, 4);
                                }
                                irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(l.f62201f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
                                return Unit.f87273a;
                            }
                            in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "LLM api failure: " + api.getMessage());
                            in.swiggy.android.pnrscan_kit.a aVarD5 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                            if (aVarD5 != null) {
                                in.swiggy.android.pnrscan_kit.a.c(aVarD5, "irctc_pnr_llm_fallback", LoggingConstants.FAILURE, 4);
                            }
                            irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(l.f62201f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
                            return Unit.f87273a;
                        }
                        irctcPnrScanHalfSheetFragment$runPipeline$1 = this;
                        if (str2 != null) {
                            in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "failure! showing error sheet");
                            irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(w.f62225f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
                        } else {
                            in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "failure! showing error sheet");
                            irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(w.f62225f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
                        }
                        return Unit.f87273a;
                    }
                    k kVar = k.f62200a;
                    Context contextRequireContext = this.f62176d.requireContext();
                    contextRequireContext.getClass();
                    synchronized (kVar) {
                        try {
                            if (!k.b) {
                                MlKit.initialize(contextRequireContext.getApplicationContext());
                                k.b = true;
                            }
                        } catch (Exception e8) {
                            in.swiggy.android.commons.utils.w.i("MLKitInit", "Initialization failed", e8);
                        }
                    }
                    Bitmap bitmap2 = this.f62177e;
                    float f2 = this.f62175c.f62245a.b;
                    this.b = 1;
                    obj = kotlinx.coroutines.n.D(o0.f88175a, new PnrOcrExtractor$recognizeText$2(bitmap2, f2, null), this);
                    if (obj == coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i2 == 1) {
                    kotlin.l.b(obj);
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str2 = this.f62174a;
                    try {
                        kotlin.l.b(obj);
                        irctcPnrScanHalfSheetFragment$runPipeline$1 = this;
                        str3 = (String) obj;
                        in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "LLM Pnr: " + str3);
                        aVarD3 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                        if (aVarD3 != null) {
                            if (str3 != null) {
                                z = false;
                            }
                            aVarD3.d(z);
                        }
                        if (str3 != null && !StringsKt.T(str3)) {
                            aVarD4 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                            if (aVarD4 != null) {
                                try {
                                    in.swiggy.android.pnrscan_kit.a.c(aVarD4, "irctc_pnr_scan_success", str3, 4);
                                } catch (PnrAnalyzeException.Api e9) {
                                    api = e9;
                                } catch (PnrAnalyzeException.Network e10) {
                                    network = e10;
                                    in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "LLM network failure: " + network.getMessage());
                                    aVarD2 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                                    if (aVarD2 != null) {
                                        in.swiggy.android.pnrscan_kit.a.c(aVarD2, "irctc_pnr_llm_fallback", LoggingConstants.FAILURE, 4);
                                    }
                                    irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(t.f62222f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
                                    return Unit.f87273a;
                                } catch (Exception e11) {
                                    exc = e11;
                                    in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "LLM fallback failed: " + exc.getMessage());
                                    aVarD1 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                                    if (aVarD1 != null) {
                                        in.swiggy.android.pnrscan_kit.a.c(aVarD1, "irctc_pnr_llm_fallback", LoggingConstants.FAILURE, 4);
                                    }
                                    irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(l.f62201f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
                                    return Unit.f87273a;
                                }
                            }
                            str2 = str3;
                        }
                        if (str2 != null || StringsKt.T(str2)) {
                            in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "failure! showing error sheet");
                            irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(w.f62225f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
                        } else {
                            in.swiggy.android.pnrscan_kit.b bVarE2 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.E1();
                            if (bVarE2 != null) {
                                bVarE2.g(str2);
                            }
                            IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d;
                            in.swiggy.android.pnrscan_kit.b bVarE3 = irctcPnrScanHalfSheetFragment.E1();
                            if (bVarE3 != null) {
                                bVarE3.m0();
                            }
                            if (irctcPnrScanHalfSheetFragment.isAdded()) {
                                irctcPnrScanHalfSheetFragment.dismissAllowingStateLoss();
                            }
                        }
                        return Unit.f87273a;
                    } catch (PnrAnalyzeException.Api e12) {
                        api = e12;
                        irctcPnrScanHalfSheetFragment$runPipeline$1 = this;
                    } catch (PnrAnalyzeException.Network e13) {
                        network = e13;
                        irctcPnrScanHalfSheetFragment$runPipeline$1 = this;
                        in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "LLM network failure: " + network.getMessage());
                        aVarD2 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                        if (aVarD2 != null) {
                            in.swiggy.android.pnrscan_kit.a.c(aVarD2, "irctc_pnr_llm_fallback", LoggingConstants.FAILURE, 4);
                        }
                        irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(t.f62222f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
                        return Unit.f87273a;
                    } catch (Exception e14) {
                        exc = e14;
                        irctcPnrScanHalfSheetFragment$runPipeline$1 = this;
                        in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "LLM fallback failed: " + exc.getMessage());
                        aVarD1 = irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.D1();
                        if (aVarD1 != null) {
                            in.swiggy.android.pnrscan_kit.a.c(aVarD1, "irctc_pnr_llm_fallback", LoggingConstants.FAILURE, 4);
                        }
                        irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(l.f62201f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
                        return Unit.f87273a;
                    }
                }
                str = (String) obj;
                while (true) {
                    if (!it.hasNext()) {
                        listE0 = EmptyList.f87280a;
                        break;
                    }
                    Regex regex = new Regex((String) it.next());
                    ArrayList arrayListG0 = CollectionsKt.G0(EmptyList.f87280a);
                    kotlin.sequences.k kVar2 = new kotlin.sequences.k(Regex.c(regex, str));
                    while (kVar2.hasNext()) {
                        String str4 = (String) CollectionsKt.W(1, ((MatchResult) kVar2.next()).a());
                        if (str4 != null && (strM = com.airbnb.lottie.compose.a.m("[\\s-]", str4, "")) != null && strM.length() == 10) {
                            arrayListG0.add(strM);
                        }
                    }
                    if (!arrayListG0.isEmpty()) {
                        listE0 = CollectionsKt.E0(arrayListG0);
                        break;
                    }
                }
            } catch (CancellationException e15) {
                throw e15;
            }
        } catch (CancellationException e16) {
            throw e16;
        } catch (Exception unused) {
            str = "";
        }
        List list = this.f62175c.f62246c;
        str.getClass();
        list.getClass();
        it = list.iterator();
        in.swiggy.android.commons.utils.w.e("IrctcPnrScan", listE0.toString());
        if (listE0.size() == 1) {
            String str5 = (String) CollectionsKt.U(listE0);
            in.swiggy.android.pnrscan_kit.a aVarD6 = this.f62176d.D1();
            if (aVarD6 != null) {
                str5.getClass();
                in.swiggy.android.pnrscan_kit.a.c(aVarD6, "irctc_pnr_scan_success", str5, 4);
            }
            str2 = str5;
        } else {
            if (listE0.size() > 1) {
                this.f62176d.M1(s.f62221f, this.f62178f);
                return Unit.f87273a;
            }
            str2 = null;
        }
        if (str2 != null) {
        }
        irctcPnrScanHalfSheetFragment$runPipeline$1 = this;
        if (str2 != null) {
            in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "failure! showing error sheet");
            irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(w.f62225f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
        } else {
            in.swiggy.android.commons.utils.w.e("IrctcPnrScan", "failure! showing error sheet");
            irctcPnrScanHalfSheetFragment$runPipeline$1.f62176d.M1(w.f62225f, irctcPnrScanHalfSheetFragment$runPipeline$1.f62178f);
        }
        return Unit.f87273a;
    }
}
