package tn.esprit.autoloc.autolocapi.io;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AgenceLoggerReporter implements IAgenceReporter {
    private static final Logger log = LoggerFactory.getLogger(AgenceLoggerReporter.class);

    @Override
    public void putHeader(String msg) {
        log.info(msg);
    }

    @Override
    public void putTarif(String msg) {
        log.info(msg);
    }

    @Override
    public void putEffectif(String msg) {
        log.info(msg);
    }

    @Override
    public String getString() {
        return "";
    }
}