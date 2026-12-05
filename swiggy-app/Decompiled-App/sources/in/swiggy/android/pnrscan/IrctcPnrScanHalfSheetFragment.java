package in.swiggy.android.pnrscan;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard;
import in.swiggy.android.pnrscan_kit.PnrScanSource;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/pnrscan/IrctcPnrScanHalfSheetFragment;", "Lin/swiggy/android/dls/bottomhalfcards/DlsBottomHalfCard;", "Lin/swiggy/android/pnrscan/databinding/a;", "<init>", "()V", "pnr-scan"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class IrctcPnrScanHalfSheetFragment extends DlsBottomHalfCard<in.swiggy.android.pnrscan.databinding.a> {
    public u1 A1;
    public final androidx.activity.result.b C1;
    public Uri T1;
    public final androidx.activity.result.b U1;
    public final androidx.activity.result.b V1;
    public final androidx.activity.result.b W1;
    public boolean x1;
    public u1 y1;

    /* JADX WARN: Multi-variable type inference failed */
    public IrctcPnrScanHalfSheetFragment() {
        super(z.fragment_irctc_pnr_scan);
        final int i2 = 1;
        androidx.activity.result.b bVarRegisterForActivityResult = registerForActivityResult(new androidx.activity.result.contract.b(false, i2), new androidx.activity.result.a(this) { // from class: in.swiggy.android.pnrscan.d
            public final /* synthetic */ IrctcPnrScanHalfSheetFragment b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                int i3 = i2;
                IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment = this.b;
                switch (i3) {
                    case 0:
                        Uri uri = (Uri) obj;
                        if (uri != null) {
                            Long lJ1 = irctcPnrScanHalfSheetFragment.J1(uri);
                            if (lJ1 != null) {
                                long jLongValue = lJ1.longValue();
                                if (jLongValue > 5242880) {
                                    irctcPnrScanHalfSheetFragment.M1(p.f62218f, PnrScanSource.PDF);
                                } else {
                                    in.swiggy.android.pnrscan_kit.a aVarD1 = irctcPnrScanHalfSheetFragment.D1();
                                    if (aVarD1 != null) {
                                        PnrScanSource pnrScanSource = PnrScanSource.PDF;
                                        pnrScanSource.getClass();
                                        aVarD1.b("irctc_pnr_imported", pnrScanSource.getValue(), o0.b(new Pair("size", String.format("%.2fMB", Arrays.copyOf(new Object[]{Double.valueOf(jLongValue / 1048576.0d)}, 1)))));
                                    }
                                    u1 u1Var = irctcPnrScanHalfSheetFragment.y1;
                                    if (u1Var != null) {
                                        u1Var.e(null);
                                    }
                                    irctcPnrScanHalfSheetFragment.y1 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(irctcPnrScanHalfSheetFragment), null, null, new IrctcPnrScanHalfSheetFragment$processPdf$1(irctcPnrScanHalfSheetFragment, uri, null), 3);
                                }
                            } else {
                                irctcPnrScanHalfSheetFragment.M1(u.f62223f, PnrScanSource.PDF);
                            }
                        } else {
                            irctcPnrScanHalfSheetFragment.H1();
                        }
                        Dialog dialog = irctcPnrScanHalfSheetFragment.getDialog();
                        if (dialog != null) {
                            dialog.hide();
                        }
                        break;
                    case 1:
                        Uri uri2 = (Uri) obj;
                        if (uri2 != null) {
                            irctcPnrScanHalfSheetFragment.I1(uri2, PnrScanSource.GALLERY);
                        } else {
                            irctcPnrScanHalfSheetFragment.H1();
                        }
                        Dialog dialog2 = irctcPnrScanHalfSheetFragment.getDialog();
                        if (dialog2 != null) {
                            dialog2.hide();
                        }
                        break;
                    case 2:
                        Uri uri3 = irctcPnrScanHalfSheetFragment.T1;
                        if (!((Boolean) obj).booleanValue() || uri3 == null) {
                            irctcPnrScanHalfSheetFragment.H1();
                        } else {
                            irctcPnrScanHalfSheetFragment.I1(uri3, PnrScanSource.CAMERA);
                        }
                        Dialog dialog3 = irctcPnrScanHalfSheetFragment.getDialog();
                        if (dialog3 != null) {
                            dialog3.hide();
                        }
                        break;
                    default:
                        Boolean bool = (Boolean) obj;
                        in.swiggy.android.pnrscan_kit.a aVarD2 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD2 != null) {
                            bool.getClass();
                            in.swiggy.android.pnrscan_kit.a.c(aVarD2, "irctc_pnr_camera_permission", String.valueOf(bool.booleanValue()), 4);
                        }
                        if (!bool.booleanValue()) {
                            irctcPnrScanHalfSheetFragment.M1(o.f62217f, PnrScanSource.CAMERA);
                        } else {
                            irctcPnrScanHalfSheetFragment.F1();
                        }
                        break;
                }
            }
        });
        bVarRegisterForActivityResult.getClass();
        this.C1 = bVarRegisterForActivityResult;
        final int i3 = 2;
        androidx.activity.result.b bVarRegisterForActivityResult2 = registerForActivityResult(new androidx.activity.result.contract.b(0 == true ? 1 : 0, i3), new androidx.activity.result.a(this) { // from class: in.swiggy.android.pnrscan.d
            public final /* synthetic */ IrctcPnrScanHalfSheetFragment b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                int i4 = i3;
                IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment = this.b;
                switch (i4) {
                    case 0:
                        Uri uri = (Uri) obj;
                        if (uri != null) {
                            Long lJ1 = irctcPnrScanHalfSheetFragment.J1(uri);
                            if (lJ1 != null) {
                                long jLongValue = lJ1.longValue();
                                if (jLongValue > 5242880) {
                                    irctcPnrScanHalfSheetFragment.M1(p.f62218f, PnrScanSource.PDF);
                                } else {
                                    in.swiggy.android.pnrscan_kit.a aVarD1 = irctcPnrScanHalfSheetFragment.D1();
                                    if (aVarD1 != null) {
                                        PnrScanSource pnrScanSource = PnrScanSource.PDF;
                                        pnrScanSource.getClass();
                                        aVarD1.b("irctc_pnr_imported", pnrScanSource.getValue(), o0.b(new Pair("size", String.format("%.2fMB", Arrays.copyOf(new Object[]{Double.valueOf(jLongValue / 1048576.0d)}, 1)))));
                                    }
                                    u1 u1Var = irctcPnrScanHalfSheetFragment.y1;
                                    if (u1Var != null) {
                                        u1Var.e(null);
                                    }
                                    irctcPnrScanHalfSheetFragment.y1 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(irctcPnrScanHalfSheetFragment), null, null, new IrctcPnrScanHalfSheetFragment$processPdf$1(irctcPnrScanHalfSheetFragment, uri, null), 3);
                                }
                            } else {
                                irctcPnrScanHalfSheetFragment.M1(u.f62223f, PnrScanSource.PDF);
                            }
                        } else {
                            irctcPnrScanHalfSheetFragment.H1();
                        }
                        Dialog dialog = irctcPnrScanHalfSheetFragment.getDialog();
                        if (dialog != null) {
                            dialog.hide();
                        }
                        break;
                    case 1:
                        Uri uri2 = (Uri) obj;
                        if (uri2 != null) {
                            irctcPnrScanHalfSheetFragment.I1(uri2, PnrScanSource.GALLERY);
                        } else {
                            irctcPnrScanHalfSheetFragment.H1();
                        }
                        Dialog dialog2 = irctcPnrScanHalfSheetFragment.getDialog();
                        if (dialog2 != null) {
                            dialog2.hide();
                        }
                        break;
                    case 2:
                        Uri uri3 = irctcPnrScanHalfSheetFragment.T1;
                        if (!((Boolean) obj).booleanValue() || uri3 == null) {
                            irctcPnrScanHalfSheetFragment.H1();
                        } else {
                            irctcPnrScanHalfSheetFragment.I1(uri3, PnrScanSource.CAMERA);
                        }
                        Dialog dialog3 = irctcPnrScanHalfSheetFragment.getDialog();
                        if (dialog3 != null) {
                            dialog3.hide();
                        }
                        break;
                    default:
                        Boolean bool = (Boolean) obj;
                        in.swiggy.android.pnrscan_kit.a aVarD2 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD2 != null) {
                            bool.getClass();
                            in.swiggy.android.pnrscan_kit.a.c(aVarD2, "irctc_pnr_camera_permission", String.valueOf(bool.booleanValue()), 4);
                        }
                        if (!bool.booleanValue()) {
                            irctcPnrScanHalfSheetFragment.M1(o.f62217f, PnrScanSource.CAMERA);
                        } else {
                            irctcPnrScanHalfSheetFragment.F1();
                        }
                        break;
                }
            }
        });
        bVarRegisterForActivityResult2.getClass();
        this.U1 = bVarRegisterForActivityResult2;
        androidx.activity.result.contract.b bVar = new androidx.activity.result.contract.b(0 == true ? 1 : 0);
        final Object[] objArr = 0 == true ? 1 : 0;
        androidx.activity.result.b bVarRegisterForActivityResult3 = registerForActivityResult(bVar, new androidx.activity.result.a(this) { // from class: in.swiggy.android.pnrscan.d
            public final /* synthetic */ IrctcPnrScanHalfSheetFragment b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                int i4 = objArr;
                IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment = this.b;
                switch (i4) {
                    case 0:
                        Uri uri = (Uri) obj;
                        if (uri != null) {
                            Long lJ1 = irctcPnrScanHalfSheetFragment.J1(uri);
                            if (lJ1 != null) {
                                long jLongValue = lJ1.longValue();
                                if (jLongValue > 5242880) {
                                    irctcPnrScanHalfSheetFragment.M1(p.f62218f, PnrScanSource.PDF);
                                } else {
                                    in.swiggy.android.pnrscan_kit.a aVarD1 = irctcPnrScanHalfSheetFragment.D1();
                                    if (aVarD1 != null) {
                                        PnrScanSource pnrScanSource = PnrScanSource.PDF;
                                        pnrScanSource.getClass();
                                        aVarD1.b("irctc_pnr_imported", pnrScanSource.getValue(), o0.b(new Pair("size", String.format("%.2fMB", Arrays.copyOf(new Object[]{Double.valueOf(jLongValue / 1048576.0d)}, 1)))));
                                    }
                                    u1 u1Var = irctcPnrScanHalfSheetFragment.y1;
                                    if (u1Var != null) {
                                        u1Var.e(null);
                                    }
                                    irctcPnrScanHalfSheetFragment.y1 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(irctcPnrScanHalfSheetFragment), null, null, new IrctcPnrScanHalfSheetFragment$processPdf$1(irctcPnrScanHalfSheetFragment, uri, null), 3);
                                }
                            } else {
                                irctcPnrScanHalfSheetFragment.M1(u.f62223f, PnrScanSource.PDF);
                            }
                        } else {
                            irctcPnrScanHalfSheetFragment.H1();
                        }
                        Dialog dialog = irctcPnrScanHalfSheetFragment.getDialog();
                        if (dialog != null) {
                            dialog.hide();
                        }
                        break;
                    case 1:
                        Uri uri2 = (Uri) obj;
                        if (uri2 != null) {
                            irctcPnrScanHalfSheetFragment.I1(uri2, PnrScanSource.GALLERY);
                        } else {
                            irctcPnrScanHalfSheetFragment.H1();
                        }
                        Dialog dialog2 = irctcPnrScanHalfSheetFragment.getDialog();
                        if (dialog2 != null) {
                            dialog2.hide();
                        }
                        break;
                    case 2:
                        Uri uri3 = irctcPnrScanHalfSheetFragment.T1;
                        if (!((Boolean) obj).booleanValue() || uri3 == null) {
                            irctcPnrScanHalfSheetFragment.H1();
                        } else {
                            irctcPnrScanHalfSheetFragment.I1(uri3, PnrScanSource.CAMERA);
                        }
                        Dialog dialog3 = irctcPnrScanHalfSheetFragment.getDialog();
                        if (dialog3 != null) {
                            dialog3.hide();
                        }
                        break;
                    default:
                        Boolean bool = (Boolean) obj;
                        in.swiggy.android.pnrscan_kit.a aVarD2 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD2 != null) {
                            bool.getClass();
                            in.swiggy.android.pnrscan_kit.a.c(aVarD2, "irctc_pnr_camera_permission", String.valueOf(bool.booleanValue()), 4);
                        }
                        if (!bool.booleanValue()) {
                            irctcPnrScanHalfSheetFragment.M1(o.f62217f, PnrScanSource.CAMERA);
                        } else {
                            irctcPnrScanHalfSheetFragment.F1();
                        }
                        break;
                }
            }
        });
        bVarRegisterForActivityResult3.getClass();
        this.V1 = bVarRegisterForActivityResult3;
        androidx.activity.result.contract.k kVar = new androidx.activity.result.contract.k(i2);
        final int i4 = 3;
        androidx.activity.result.b bVarRegisterForActivityResult4 = registerForActivityResult(kVar, new androidx.activity.result.a(this) { // from class: in.swiggy.android.pnrscan.d
            public final /* synthetic */ IrctcPnrScanHalfSheetFragment b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                int i5 = i4;
                IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment = this.b;
                switch (i5) {
                    case 0:
                        Uri uri = (Uri) obj;
                        if (uri != null) {
                            Long lJ1 = irctcPnrScanHalfSheetFragment.J1(uri);
                            if (lJ1 != null) {
                                long jLongValue = lJ1.longValue();
                                if (jLongValue > 5242880) {
                                    irctcPnrScanHalfSheetFragment.M1(p.f62218f, PnrScanSource.PDF);
                                } else {
                                    in.swiggy.android.pnrscan_kit.a aVarD1 = irctcPnrScanHalfSheetFragment.D1();
                                    if (aVarD1 != null) {
                                        PnrScanSource pnrScanSource = PnrScanSource.PDF;
                                        pnrScanSource.getClass();
                                        aVarD1.b("irctc_pnr_imported", pnrScanSource.getValue(), o0.b(new Pair("size", String.format("%.2fMB", Arrays.copyOf(new Object[]{Double.valueOf(jLongValue / 1048576.0d)}, 1)))));
                                    }
                                    u1 u1Var = irctcPnrScanHalfSheetFragment.y1;
                                    if (u1Var != null) {
                                        u1Var.e(null);
                                    }
                                    irctcPnrScanHalfSheetFragment.y1 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(irctcPnrScanHalfSheetFragment), null, null, new IrctcPnrScanHalfSheetFragment$processPdf$1(irctcPnrScanHalfSheetFragment, uri, null), 3);
                                }
                            } else {
                                irctcPnrScanHalfSheetFragment.M1(u.f62223f, PnrScanSource.PDF);
                            }
                        } else {
                            irctcPnrScanHalfSheetFragment.H1();
                        }
                        Dialog dialog = irctcPnrScanHalfSheetFragment.getDialog();
                        if (dialog != null) {
                            dialog.hide();
                        }
                        break;
                    case 1:
                        Uri uri2 = (Uri) obj;
                        if (uri2 != null) {
                            irctcPnrScanHalfSheetFragment.I1(uri2, PnrScanSource.GALLERY);
                        } else {
                            irctcPnrScanHalfSheetFragment.H1();
                        }
                        Dialog dialog2 = irctcPnrScanHalfSheetFragment.getDialog();
                        if (dialog2 != null) {
                            dialog2.hide();
                        }
                        break;
                    case 2:
                        Uri uri3 = irctcPnrScanHalfSheetFragment.T1;
                        if (!((Boolean) obj).booleanValue() || uri3 == null) {
                            irctcPnrScanHalfSheetFragment.H1();
                        } else {
                            irctcPnrScanHalfSheetFragment.I1(uri3, PnrScanSource.CAMERA);
                        }
                        Dialog dialog3 = irctcPnrScanHalfSheetFragment.getDialog();
                        if (dialog3 != null) {
                            dialog3.hide();
                        }
                        break;
                    default:
                        Boolean bool = (Boolean) obj;
                        in.swiggy.android.pnrscan_kit.a aVarD2 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD2 != null) {
                            bool.getClass();
                            in.swiggy.android.pnrscan_kit.a.c(aVarD2, "irctc_pnr_camera_permission", String.valueOf(bool.booleanValue()), 4);
                        }
                        if (!bool.booleanValue()) {
                            irctcPnrScanHalfSheetFragment.M1(o.f62217f, PnrScanSource.CAMERA);
                        } else {
                            irctcPnrScanHalfSheetFragment.F1();
                        }
                        break;
                }
            }
        });
        bVarRegisterForActivityResult4.getClass();
        this.W1 = bVarRegisterForActivityResult4;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final void A1() {
        in.swiggy.android.pnrscan_kit.b bVarE1;
        in.swiggy.android.pnrscan_kit.a aVarD1 = D1();
        if (aVarD1 != null) {
            in.swiggy.android.pnrscan_kit.a.a(aVarD1, "dismiss");
        }
        if (this.x1 || (bVarE1 = E1()) == null) {
            return;
        }
        bVarE1.U();
    }

    public final in.swiggy.android.pnrscan_kit.a D1() {
        in.swiggy.android.pnrscan_kit.b bVarE1 = E1();
        if (bVarE1 != null) {
            return bVarE1.H();
        }
        return null;
    }

    public final in.swiggy.android.pnrscan_kit.b E1() {
        LayoutInflater.Factory activity = getActivity();
        if (activity instanceof in.swiggy.android.pnrscan_kit.b) {
            return (in.swiggy.android.pnrscan_kit.b) activity;
        }
        return null;
    }

    public final void F1() {
        File file = new File(requireContext().getFilesDir(), "images");
        file.mkdirs();
        File file2 = new File(file, defpackage.w.h(System.currentTimeMillis(), "irctc_pnr_", ".jpg"));
        Uri uriForFile = FileProvider.getUriForFile(requireContext(), requireContext().getPackageName() + ".provider", file2);
        this.T1 = uriForFile;
        try {
            this.U1.a(uriForFile);
        } catch (ActivityNotFoundException unused) {
            M1(n.f62203f, PnrScanSource.CAMERA);
        }
    }

    public final void H1() {
        in.swiggy.android.pnrscan_kit.b bVarE1 = E1();
        if (bVarE1 != null) {
            bVarE1.U();
        }
        if (isAdded()) {
            dismissAllowingStateLoss();
        }
    }

    public final void I1(Uri uri, PnrScanSource pnrScanSource) {
        Long lJ1 = J1(uri);
        m mVar = m.f62202f;
        if (lJ1 == null) {
            M1(mVar, pnrScanSource);
            return;
        }
        long jLongValue = lJ1.longValue();
        if (jLongValue > 5242880) {
            M1(r.f62220f, pnrScanSource);
            return;
        }
        in.swiggy.android.pnrscan_kit.a aVarD1 = D1();
        if (aVarD1 != null) {
            pnrScanSource.getClass();
            aVarD1.b("irctc_pnr_imported", pnrScanSource.getValue(), o0.b(new Pair("size", String.format("%.2fMB", Arrays.copyOf(new Object[]{Double.valueOf(jLongValue / 1048576.0d)}, 1)))));
        }
        Bitmap bitmap = null;
        try {
            InputStream inputStreamOpenInputStream = requireContext().getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream);
                    inputStreamOpenInputStream.close();
                    bitmap = bitmapDecodeStream;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(inputStreamOpenInputStream, th);
                        throw th2;
                    }
                }
            }
        } catch (Exception unused) {
        }
        if (bitmap == null) {
            M1(mVar, pnrScanSource);
        } else {
            L1(bitmap, pnrScanSource);
        }
    }

    public final Long J1(Uri uri) {
        try {
            InputStream inputStreamOpenInputStream = requireContext().getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            try {
                Long lValueOf = Long.valueOf(inputStreamOpenInputStream.available());
                inputStreamOpenInputStream.close();
                return lValueOf;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(inputStreamOpenInputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.e("IrctcPnrScanHalfSheet", "Failed to read content length for " + uri + ComposeSessionReplayConstants.Formats.COLON_SPACE + e2.getMessage());
            return null;
        }
    }

    public final void L1(Bitmap bitmap, PnrScanSource pnrScanSource) {
        in.swiggy.android.pnrscan_kit.o oVar;
        in.swiggy.android.pnrscan_kit.b bVarE1 = E1();
        if (bVarE1 != null) {
            bVarE1.X();
        }
        in.swiggy.android.pnrscan_kit.b bVarE2 = E1();
        if (bVarE2 == null || (oVar = bVarE2.k0()) == null) {
            oVar = new in.swiggy.android.pnrscan_kit.o();
        }
        in.swiggy.android.pnrscan_kit.o oVar2 = oVar;
        u1 u1Var = this.A1;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.A1 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new IrctcPnrScanHalfSheetFragment$runPipeline$1(oVar2, this, bitmap, pnrScanSource, null), 3);
    }

    public final void M1(x xVar, PnrScanSource pnrScanSource) {
        FragmentManager supportFragmentManager;
        this.x1 = true;
        in.swiggy.android.pnrscan_kit.b bVarE1 = E1();
        if (bVarE1 != null) {
            bVarE1.m0();
        }
        if (isAdded()) {
            dismissAllowingStateLoss();
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || supportFragmentManager.isStateSaved()) {
            return;
        }
        xVar.getClass();
        IrctcPnrScanErrorFragment irctcPnrScanErrorFragment = new IrctcPnrScanErrorFragment();
        Bundle bundle = new Bundle();
        bundle.putString("arg_error_key", xVar.f62226a);
        if (pnrScanSource != null) {
            bundle.putString("arg_source", pnrScanSource.getValue());
        }
        irctcPnrScanErrorFragment.setArguments(bundle);
        in.swiggy.android.dodineoutwidgets.di.a.M(irctcPnrScanErrorFragment, supportFragmentManager, "IrctcPnrScanErrorSheet", false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        this.R = com.facebook.appevents.c.E(context);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        in.swiggy.android.pnrscan_kit.b bVarE1;
        dialogInterface.getClass();
        in.swiggy.android.pnrscan_kit.a aVarD1 = D1();
        if (aVarD1 != null) {
            in.swiggy.android.pnrscan_kit.a.a(aVarD1, "dismiss");
        }
        if (this.x1 || (bVarE1 = E1()) == null) {
            return;
        }
        bVarE1.U();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        if (bundle == null || (string = bundle.getString("key_camera_photo_uri")) == null) {
            return;
        }
        this.T1 = Uri.parse(string);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        Uri uri = this.T1;
        if (uri != null) {
            bundle.putString("key_camera_photo_uri", uri.toString());
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            super.onStart();
        } catch (WindowManager.BadTokenException unused) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        } catch (IllegalStateException unused2) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.pnrscan_kit.a aVarD1 = D1();
        if (aVarD1 != null) {
            in.swiggy.android.pnrscan_kit.a.c(aVarD1, "irctc_pnr_scan_sheet_shown", null, 6);
        }
        View view2 = this.U;
        if (view2 != null) {
            view = view2;
        }
        androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        in.swiggy.android.pnrscan.databinding.a aVar = (in.swiggy.android.pnrscan.databinding.a) androidx.databinding.z.l(view);
        if (aVar == null) {
            return;
        }
        final int i2 = 0;
        aVar.x.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.pnrscan.c
            public final /* synthetic */ IrctcPnrScanHalfSheetFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i3 = i2;
                IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.pnrscan_kit.a aVarD2 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD2 != null) {
                            in.swiggy.android.pnrscan_kit.a.a(aVarD2, "gallery_scan");
                        }
                        irctcPnrScanHalfSheetFragment.C1.a(com.payu.otpparser.d.o(androidx.activity.result.contract.h.f200a));
                        break;
                    case 1:
                        in.swiggy.android.pnrscan_kit.a aVarD3 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD3 != null) {
                            in.swiggy.android.pnrscan_kit.a.a(aVarD3, "camera_scan");
                        }
                        Context contextRequireContext = irctcPnrScanHalfSheetFragment.requireContext();
                        contextRequireContext.getClass();
                        if (androidx.compose.ui.graphics.b.a(contextRequireContext, "android.permission.CAMERA") != 0) {
                            irctcPnrScanHalfSheetFragment.W1.a("android.permission.CAMERA");
                        } else {
                            irctcPnrScanHalfSheetFragment.F1();
                        }
                        break;
                    default:
                        in.swiggy.android.pnrscan_kit.a aVarD4 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD4 != null) {
                            in.swiggy.android.pnrscan_kit.a.a(aVarD4, "pdf_scan");
                        }
                        irctcPnrScanHalfSheetFragment.V1.a(new String[]{"application/pdf"});
                        break;
                }
            }
        });
        final int i3 = 1;
        aVar.w.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.pnrscan.c
            public final /* synthetic */ IrctcPnrScanHalfSheetFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i4 = i3;
                IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.pnrscan_kit.a aVarD2 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD2 != null) {
                            in.swiggy.android.pnrscan_kit.a.a(aVarD2, "gallery_scan");
                        }
                        irctcPnrScanHalfSheetFragment.C1.a(com.payu.otpparser.d.o(androidx.activity.result.contract.h.f200a));
                        break;
                    case 1:
                        in.swiggy.android.pnrscan_kit.a aVarD3 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD3 != null) {
                            in.swiggy.android.pnrscan_kit.a.a(aVarD3, "camera_scan");
                        }
                        Context contextRequireContext = irctcPnrScanHalfSheetFragment.requireContext();
                        contextRequireContext.getClass();
                        if (androidx.compose.ui.graphics.b.a(contextRequireContext, "android.permission.CAMERA") != 0) {
                            irctcPnrScanHalfSheetFragment.W1.a("android.permission.CAMERA");
                        } else {
                            irctcPnrScanHalfSheetFragment.F1();
                        }
                        break;
                    default:
                        in.swiggy.android.pnrscan_kit.a aVarD4 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD4 != null) {
                            in.swiggy.android.pnrscan_kit.a.a(aVarD4, "pdf_scan");
                        }
                        irctcPnrScanHalfSheetFragment.V1.a(new String[]{"application/pdf"});
                        break;
                }
            }
        });
        final int i4 = 2;
        aVar.y.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.pnrscan.c
            public final /* synthetic */ IrctcPnrScanHalfSheetFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i5 = i4;
                IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.pnrscan_kit.a aVarD2 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD2 != null) {
                            in.swiggy.android.pnrscan_kit.a.a(aVarD2, "gallery_scan");
                        }
                        irctcPnrScanHalfSheetFragment.C1.a(com.payu.otpparser.d.o(androidx.activity.result.contract.h.f200a));
                        break;
                    case 1:
                        in.swiggy.android.pnrscan_kit.a aVarD3 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD3 != null) {
                            in.swiggy.android.pnrscan_kit.a.a(aVarD3, "camera_scan");
                        }
                        Context contextRequireContext = irctcPnrScanHalfSheetFragment.requireContext();
                        contextRequireContext.getClass();
                        if (androidx.compose.ui.graphics.b.a(contextRequireContext, "android.permission.CAMERA") != 0) {
                            irctcPnrScanHalfSheetFragment.W1.a("android.permission.CAMERA");
                        } else {
                            irctcPnrScanHalfSheetFragment.F1();
                        }
                        break;
                    default:
                        in.swiggy.android.pnrscan_kit.a aVarD4 = irctcPnrScanHalfSheetFragment.D1();
                        if (aVarD4 != null) {
                            in.swiggy.android.pnrscan_kit.a.a(aVarD4, "pdf_scan");
                        }
                        irctcPnrScanHalfSheetFragment.V1.a(new String[]{"application/pdf"});
                        break;
                }
            }
        });
    }
}
