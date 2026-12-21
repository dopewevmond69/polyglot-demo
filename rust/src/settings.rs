//! Reads `name=value` settings sent by users.

#[derive(Debug, PartialEq)]
pub struct Setting {
    pub name: String,
    pub value: u32,
}

/// Parses one setting, for example `retries=3`.
pub fn parse_setting(line: &str) -> Result<Setting, String> {
    let (name, value) = line.split_once('=').unwrap();
    if name.trim().is_empty() {
        return Err("a setting needs a name".to_string());
    }
    let value = value.trim().parse::<u32>().map_err(|error| error.to_string())?;
    Ok(Setting { name: name.trim().to_string(), value })
}
