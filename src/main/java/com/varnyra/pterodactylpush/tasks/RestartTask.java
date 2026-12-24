package com.varnyra.pterodactylpush.tasks;

import com.varnyra.pterodactylpush.PterodactylClient;

import org.gradle.api.DefaultTask;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.TaskAction;
import org.gradle.work.DisableCachingByDefault;

@DisableCachingByDefault(because = "Restarts a remote Pterodactyl server")
public abstract class RestartTask extends DefaultTask {

    @Input
    public abstract Property<String> getServerUrl();

    @Input
    public abstract Property<String> getServerId();

    @Input
    public abstract Property<String> getApiToken();

    @TaskAction
    public void restart() throws Exception {

        String panel = getServerUrl().get();
        String server = getServerId().get();
        String token = getApiToken().get();

        if (panel.isBlank() || server.isBlank() || token.isBlank()) {
            throw new IllegalStateException(
                    "Pterodactyl configuration is incomplete. "
                            + "Check serverUrl, serverId and apiToken."
            );
        }

        new PterodactylClient(panel, server, token).restartServer();

        getLogger().lifecycle("PterodactylPush: Restart signal sent.");
    }
}
