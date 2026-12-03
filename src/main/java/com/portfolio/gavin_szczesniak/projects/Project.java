package com.portfolio.gavin_szczesniak.projects;

import java.util.ArrayList;

public record Project(Long id, String title, String timeline, ArrayList<String> tags, String description, String status) {
}
