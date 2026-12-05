package com.newrelic.agent.android.sessionReplay.capture;

import android.view.View;
import android.widget.AbsSeekBar;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.semantics.a0;
import androidx.compose.ui.semantics.k;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.viewinterop.c;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposeBlockedViewThingy;
import com.newrelic.agent.android.sessionReplay.compose.ComposeViewDetails;
import com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionUtils;
import com.newrelic.agent.android.sessionReplay.viewMapper.ComposeEditTextThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.ComposeImageThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.ComposeRadioButtonThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.ComposeSliderThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.ComposeSwitchThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.ComposeTextViewThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayBlockedViewThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayCompoundButtonThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayEditTextThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayImageViewThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayProgressBarThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplaySeekBarThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplaySliderThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface;
import com.newrelic.agent.android.sessionReplay.viewMapper.ViewDetails;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayThingyRecorder {
    private final AgentConfiguration agentConfiguration;

    public SessionReplayThingyRecorder(AgentConfiguration agentConfiguration) {
        this.agentConfiguration = agentConfiguration;
    }

    public SessionReplayViewThingyInterface recordBlockedComposeView(t tVar, float f2) {
        return new ComposeBlockedViewThingy(new ComposeViewDetails(tVar, f2), tVar, this.agentConfiguration);
    }

    public SessionReplayViewThingyInterface recordBlockedView(View view) {
        return new SessionReplayBlockedViewThingy(new ViewDetails(view));
    }

    public SessionReplayViewThingyInterface recordView(t tVar, float f2) {
        f0 layoutNode = ReflectionUtils.getLayoutNode(tVar);
        c cVar = layoutNode.p;
        if ((cVar != null ? cVar.getInteropView() : null) != null) {
            c cVar2 = layoutNode.p;
            return recordView(cVar2 != null ? cVar2.getInteropView() : null);
        }
        ComposeViewDetails composeViewDetails = new ComposeViewDetails(tVar, f2);
        if (tVar.k().f8241a.c(w.G)) {
            return new ComposeEditTextThingy(composeViewDetails, tVar, this.agentConfiguration);
        }
        if (tVar.k().f8241a.c(w.C)) {
            return new ComposeTextViewThingy(composeViewDetails, tVar, this.agentConfiguration);
        }
        if (tVar.k().f8241a.c(w.f8256c)) {
            return new ComposeSliderThingy(composeViewDetails, tVar, this.agentConfiguration);
        }
        if (layoutNode.x.toString().contains("Image")) {
            return new ComposeImageThingy(composeViewDetails, tVar, this.agentConfiguration);
        }
        n nVarK = tVar.k();
        a0 a0Var = w.z;
        if (nVarK.f8241a.c(a0Var)) {
            switch (((k) tVar.k().c(a0Var)).toString()) {
                case "Switch":
                    if (t.j(7, tVar).isEmpty()) {
                        return new ComposeSwitchThingy(composeViewDetails, tVar, this.agentConfiguration);
                    }
                    break;
                case "Image":
                    return new ComposeImageThingy(composeViewDetails, tVar, this.agentConfiguration);
                case "RadioButton":
                    if (t.j(7, tVar).isEmpty()) {
                        return new ComposeRadioButtonThingy(composeViewDetails, tVar, this.agentConfiguration);
                    }
                    break;
            }
        }
        return new SessionReplayComposeViewThingy(composeViewDetails, tVar, this.agentConfiguration);
    }

    public SessionReplayViewThingyInterface recordView(View view) {
        ViewDetails viewDetails = new ViewDetails(view);
        if (view instanceof EditText) {
            return new SessionReplayEditTextThingy(viewDetails, (EditText) view, this.agentConfiguration);
        }
        if (view instanceof CompoundButton) {
            return new SessionReplayCompoundButtonThingy(viewDetails, (CompoundButton) view, this.agentConfiguration);
        }
        if (view instanceof AbsSeekBar) {
            return new SessionReplaySeekBarThingy(viewDetails, (AbsSeekBar) view);
        }
        if (view instanceof ProgressBar) {
            return new SessionReplayProgressBarThingy(viewDetails, (ProgressBar) view);
        }
        if (SessionReplaySliderThingy.isSlider(view)) {
            return new SessionReplaySliderThingy(viewDetails, view);
        }
        if (view instanceof ImageView) {
            return new SessionReplayImageViewThingy(viewDetails, (ImageView) view, this.agentConfiguration);
        }
        if (view instanceof TextView) {
            return new SessionReplayTextViewThingy(viewDetails, (TextView) view, this.agentConfiguration);
        }
        return new SessionReplayViewThingy(viewDetails);
    }
}
