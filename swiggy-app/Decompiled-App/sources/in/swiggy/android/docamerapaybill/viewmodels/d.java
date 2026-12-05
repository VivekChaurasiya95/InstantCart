package in.swiggy.android.docamerapaybill.viewmodels;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.databinding.ObservableField;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.ValidationData;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f45445a;
    public final /* synthetic */ e b;

    public d(e eVar) {
        this.b = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0112 A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:8:0x0021, B:10:0x0036, B:12:0x004c, B:13:0x0053, B:16:0x005e, B:20:0x008c, B:22:0x009c, B:24:0x00a6, B:26:0x00b2, B:28:0x00b6, B:30:0x00c2, B:69:0x0156, B:35:0x00cd, B:37:0x00d5, B:39:0x00dd, B:41:0x00e3, B:43:0x00eb, B:45:0x00f1, B:47:0x00f7, B:49:0x00ff, B:51:0x0105, B:52:0x0112, B:54:0x011a, B:56:0x0122, B:58:0x0128, B:60:0x0130, B:62:0x0136, B:64:0x013c, B:66:0x0144, B:68:0x014a, B:19:0x0078), top: B:74:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x011a A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:8:0x0021, B:10:0x0036, B:12:0x004c, B:13:0x0053, B:16:0x005e, B:20:0x008c, B:22:0x009c, B:24:0x00a6, B:26:0x00b2, B:28:0x00b6, B:30:0x00c2, B:69:0x0156, B:35:0x00cd, B:37:0x00d5, B:39:0x00dd, B:41:0x00e3, B:43:0x00eb, B:45:0x00f1, B:47:0x00f7, B:49:0x00ff, B:51:0x0105, B:52:0x0112, B:54:0x011a, B:56:0x0122, B:58:0x0128, B:60:0x0130, B:62:0x0136, B:64:0x013c, B:66:0x0144, B:68:0x014a, B:19:0x0078), top: B:74:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0122 A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:8:0x0021, B:10:0x0036, B:12:0x004c, B:13:0x0053, B:16:0x005e, B:20:0x008c, B:22:0x009c, B:24:0x00a6, B:26:0x00b2, B:28:0x00b6, B:30:0x00c2, B:69:0x0156, B:35:0x00cd, B:37:0x00d5, B:39:0x00dd, B:41:0x00e3, B:43:0x00eb, B:45:0x00f1, B:47:0x00f7, B:49:0x00ff, B:51:0x0105, B:52:0x0112, B:54:0x011a, B:56:0x0122, B:58:0x0128, B:60:0x0130, B:62:0x0136, B:64:0x013c, B:66:0x0144, B:68:0x014a, B:19:0x0078), top: B:74:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0127  */
    /* JADX WARN: Code duplicated, block: B:60:0x0130 A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:8:0x0021, B:10:0x0036, B:12:0x004c, B:13:0x0053, B:16:0x005e, B:20:0x008c, B:22:0x009c, B:24:0x00a6, B:26:0x00b2, B:28:0x00b6, B:30:0x00c2, B:69:0x0156, B:35:0x00cd, B:37:0x00d5, B:39:0x00dd, B:41:0x00e3, B:43:0x00eb, B:45:0x00f1, B:47:0x00f7, B:49:0x00ff, B:51:0x0105, B:52:0x0112, B:54:0x011a, B:56:0x0122, B:58:0x0128, B:60:0x0130, B:62:0x0136, B:64:0x013c, B:66:0x0144, B:68:0x014a, B:19:0x0078), top: B:74:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x013c A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:8:0x0021, B:10:0x0036, B:12:0x004c, B:13:0x0053, B:16:0x005e, B:20:0x008c, B:22:0x009c, B:24:0x00a6, B:26:0x00b2, B:28:0x00b6, B:30:0x00c2, B:69:0x0156, B:35:0x00cd, B:37:0x00d5, B:39:0x00dd, B:41:0x00e3, B:43:0x00eb, B:45:0x00f1, B:47:0x00f7, B:49:0x00ff, B:51:0x0105, B:52:0x0112, B:54:0x011a, B:56:0x0122, B:58:0x0128, B:60:0x0130, B:62:0x0136, B:64:0x013c, B:66:0x0144, B:68:0x014a, B:19:0x0078), top: B:74:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0144 A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:8:0x0021, B:10:0x0036, B:12:0x004c, B:13:0x0053, B:16:0x005e, B:20:0x008c, B:22:0x009c, B:24:0x00a6, B:26:0x00b2, B:28:0x00b6, B:30:0x00c2, B:69:0x0156, B:35:0x00cd, B:37:0x00d5, B:39:0x00dd, B:41:0x00e3, B:43:0x00eb, B:45:0x00f1, B:47:0x00f7, B:49:0x00ff, B:51:0x0105, B:52:0x0112, B:54:0x011a, B:56:0x0122, B:58:0x0128, B:60:0x0130, B:62:0x0136, B:64:0x013c, B:66:0x0144, B:68:0x014a, B:19:0x0078), top: B:74:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0149  */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ValidationData validationData;
        String maxValidationInfo;
        TextInfoV2 textInfoV2;
        String title;
        ValidationData validationData2;
        String maxValidationInfo2;
        DoTextInfoV2 doTextInfoV2;
        e eVar = this.b;
        ObservableField observableField = eVar.T1;
        ObservableField observableField2 = eVar.Z;
        ObservableField observableField3 = eVar.c0;
        String str = "";
        if (this.f45445a) {
            return;
        }
        this.f45445a = true;
        observableField3.f(Boolean.FALSE);
        if (editable != null) {
            try {
                String strReplace = new Regex("[^\\d]").replace(editable.toString(), "");
                if (com.google.android.play.core.appupdate.b.t0(strReplace)) {
                    observableField2.f(null);
                    eVar.p0 = 0L;
                    f fVarE4 = eVar.e4();
                    fVarE4.W = false;
                    fVarE4.V3(null);
                    if (!fVarE4.J.b) {
                        f.W3(fVarE4.O, fVarE4.N);
                    }
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.n(false);
                    observableField.f("");
                } else {
                    eVar.p0 = Long.parseLong(strReplace);
                    eVar.e4().Z3(eVar.p0);
                    if (!eVar.e4().J.b) {
                        String str2 = new DecimalFormat("#,##,###").format(eVar.p0);
                        str2.getClass();
                        strReplace = "₹".concat(str2);
                    }
                    observableField2.f(strReplace);
                    observableField3.f(Boolean.TRUE);
                    if (!eVar.e4().W && eVar.e4().J.b && (doTextInfoV2 = (DoTextInfoV2) eVar.e4().P.b) != null && doTextInfoV2.f79603d) {
                        DoTextInfoV2 doTextInfoV3 = (DoTextInfoV2) eVar.e4().P.b;
                        String str3 = doTextInfoV3 != null ? doTextInfoV3.f79601a : null;
                        if (str3 != null) {
                            str = str3;
                        }
                    } else if (!eVar.e4().W) {
                        ValidationData validationData3 = eVar.e4().S;
                        String minValidationInfo = validationData3 != null ? validationData3.getMinValidationInfo() : null;
                        TextInfoV2 textInfoV3 = eVar.e4().X;
                        if (Intrinsics.e(minValidationInfo, textInfoV3 != null ? textInfoV3.getTitle() : null)) {
                            ValidationData validationData4 = eVar.e4().S;
                            str = "Less amount entered. " + (validationData4 != null ? validationData4.getMinValidationInfo() : null);
                        } else if (!eVar.e4().W) {
                            validationData = eVar.e4().S;
                            if (validationData != null) {
                                maxValidationInfo = validationData.getMaxValidationInfo();
                            } else {
                                maxValidationInfo = null;
                            }
                            textInfoV2 = eVar.e4().X;
                            if (textInfoV2 != null) {
                                title = textInfoV2.getTitle();
                            } else {
                                title = null;
                            }
                            if (Intrinsics.e(maxValidationInfo, title)) {
                                validationData2 = eVar.e4().S;
                                if (validationData2 != null) {
                                    maxValidationInfo2 = validationData2.getMaxValidationInfo();
                                } else {
                                    maxValidationInfo2 = null;
                                }
                                str = "Amount limit exceeded. " + maxValidationInfo2;
                            }
                        }
                    } else if (!eVar.e4().W) {
                        validationData = eVar.e4().S;
                        if (validationData != null) {
                            maxValidationInfo = validationData.getMaxValidationInfo();
                        } else {
                            maxValidationInfo = null;
                        }
                        textInfoV2 = eVar.e4().X;
                        if (textInfoV2 != null) {
                            title = textInfoV2.getTitle();
                        } else {
                            title = null;
                        }
                        if (Intrinsics.e(maxValidationInfo, title)) {
                            validationData2 = eVar.e4().S;
                            if (validationData2 != null) {
                                maxValidationInfo2 = validationData2.getMaxValidationInfo();
                            } else {
                                maxValidationInfo2 = null;
                            }
                            str = "Amount limit exceeded. " + maxValidationInfo2;
                        }
                    }
                    observableField.f(str);
                }
            } catch (Exception e2) {
                eVar.d4().a("text_watcher_exception", e.Y3(eVar, e2.getMessage(), null, null, 6));
            }
        }
        this.f45445a = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
