package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.node.f0;
import androidx.compose.ui.platform.u;
import androidx.compose.ui.semantics.a0;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.v;
import com.newrelic.agent.android.sessionReplay.capture.SessionReplayThingyRecorder;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionUtils;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class ComposeTreeCapture {
    private final SessionReplayThingyRecorder recorder;

    public ComposeTreeCapture(SessionReplayThingyRecorder sessionReplayThingyRecorder) {
        this.recorder = sessionReplayThingyRecorder;
    }

    private SessionReplayViewThingyInterface captureChildren(t tVar, float f2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        tVar.getClass();
        for (t tVar2 : t.j(7, tVar)) {
            n nVarK = tVar2.k();
            a0 a0Var = NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey;
            String str = nVarK.f8241a.c(a0Var) ? (String) nVarK.c(a0Var) : "";
            if (ComposeSessionReplayConstants.PrivacyTags.BLOCK.equals(str)) {
                arrayList.add(this.recorder.recordBlockedComposeView(tVar2, f2));
            } else {
                boolean zEquals = ComposeSessionReplayConstants.PrivacyTags.MASK.equals(str);
                boolean zEquals2 = ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(str);
                boolean z3 = true;
                boolean z4 = false;
                if (!zEquals) {
                    if (zEquals2 && !z) {
                        nVarK.a(a0Var, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
                    } else if (z) {
                        nVarK.a(a0Var, ComposeSessionReplayConstants.PrivacyTags.MASK);
                    } else if (z2) {
                        nVarK.a(a0Var, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
                    } else {
                        z3 = false;
                    }
                    z4 = true;
                    z3 = false;
                }
                arrayList.add(captureChildren(tVar2, f2, z3, z4));
            }
        }
        SessionReplayViewThingyInterface sessionReplayViewThingyInterfaceRecordView = this.recorder.recordView(tVar, f2);
        sessionReplayViewThingyInterfaceRecordView.setSubviews(arrayList);
        return sessionReplayViewThingyInterfaceRecordView;
    }

    private boolean shouldRecordView(t tVar) {
        if (tVar == null) {
            return false;
        }
        try {
            f0 layoutNode = ReflectionUtils.getLayoutNode(tVar);
            return layoutNode != null && layoutNode.I();
        } catch (Exception unused) {
            return false;
        }
    }

    public SessionReplayViewThingyInterface captureComposeView(u uVar) {
        if (uVar == null) {
            return null;
        }
        float f2 = uVar.getResources().getDisplayMetrics().density;
        v semanticsOwner = uVar.getSemanticsOwner();
        if (semanticsOwner == null) {
            return null;
        }
        t tVarA = semanticsOwner.a();
        n nVarK = tVarA.k();
        a0 a0Var = NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey;
        String str = nVarK.f8241a.c(a0Var) ? (String) nVarK.c(a0Var) : "";
        return ComposeSessionReplayConstants.PrivacyTags.BLOCK.equals(str) ? this.recorder.recordBlockedComposeView(tVarA, f2) : captureChildren(tVarA, f2, ComposeSessionReplayConstants.PrivacyTags.MASK.equals(str), ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(str));
    }
}
